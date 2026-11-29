# Baut und signiert den Release-APK von Infeel.
#
# Voraussetzung (einmalig): Keystore unter $KeystorePath, erstellt mit:
#   keytool -genkeypair -v -keystore "D:\Nextcloud\developing\keys\infeel-upload.keystore" `
#     -alias infeel -keyalg RSA -keysize 2048 -validity 36500 -storetype PKCS12
#
# Nutzung:
#   .\sign-release.ps1                          # Standard-Keystore
#   .\sign-release.ps1 -KeystorePath "C:\..."   # anderer Keystore
#
# Ausgabe: fastlane\infeel-release.apk (signiert und verteilbar)

param(
    [string]$KeystorePath = "D:\Nextcloud\developing\keys\infeel-upload.keystore"
)

if (-not (Test-Path $KeystorePath)) {
    Write-Error "Keystore nicht gefunden: $KeystorePath"
    Write-Host "Einmalig erstellen (Passwort unbedingt im Passwort-Manager sichern!):"
    Write-Host '  keytool -genkeypair -v -keystore "D:\Nextcloud\developing\keys\infeel-upload.keystore" -alias infeel -keyalg RSA -keysize 2048 -validity 36500 -storetype PKCS12'
    exit 1
}

# --- JAVA_HOME pruefen / reparieren (gradlew.bat braucht ein gueltiges JDK) ---
$oldJavaHome = $env:JAVA_HOME
$javaOk = $oldJavaHome -and (Test-Path (Join-Path $oldJavaHome "bin\java.exe"))
if (-not $javaOk) {
    $jbr = @(
        "C:\Program Files\Android\Android Studio1\jbr",
        "C:\Program Files\Android\Android Studio\jbr"
    ) | Where-Object { Test-Path (Join-Path $_ "bin\java.exe") } | Select-Object -First 1
    if ($jbr) {
        $env:JAVA_HOME = $jbr
        Write-Host "JAVA_HOME war ungueltig ($oldJavaHome) – verwende Android-Studio-JDK: $jbr" -ForegroundColor Yellow
    } else {
        Write-Error "Kein gueltiges JDK gefunden. Setze JAVA_HOME auf ein JDK (z. B. das Android-Studio-jbr)."
        exit 1
    }
}

Write-Host "== Infeel Release-Signierung ==" -ForegroundColor Cyan

$sec = Read-Host "Keystore-Passwort" -AsSecureString
$bstr = [Runtime.InteropServices.Marshal]::SecureStringToBSTR($sec)
$password = [Runtime.InteropServices.Marshal]::PtrToStringBSTR($bstr)
[Runtime.InteropServices.Marshal]::ZeroFreeBSTR($bstr)

# Argumente als Array (Splatting): PowerShell parst sonst "-Pandroid.injected..."
# als Parameter "-Pandroid" + Wert ".injected..." (Punkt beendet den Parameternamen).
$gradleArgs = @(
    "assembleRelease",
    "-Pandroid.injected.signing.store.type=PKCS12",
    "-Pandroid.injected.signing.store.file=$KeystorePath",
    "-Pandroid.injected.signing.store.password=$password",
    "-Pandroid.injected.signing.key.alias=infeel",
    "-Pandroid.injected.signing.key.password=$password"
)
& .\gradlew.bat @gradleArgs
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }

Copy-Item "app\build\outputs\apk\release\app-release.apk" "fastlane\infeel-release.apk" -Force
Write-Host ""
Write-Host "Fertig! Signierte APK: fastlane\infeel-release.apk" -ForegroundColor Green
