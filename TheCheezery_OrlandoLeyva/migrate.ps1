$srcBase = "C:\Users\Orlando Leyva\Documents\AndroidStudio\TheCheezery_OrlandoLeyva"
$dstBase = "C:\Users\Orlando Leyva\Documents\AndroidStudio\TheCheezery_OrlandoLeyva"

$src = "$srcBase\app\src\main"
$dst = "$dstBase\app\src\main"

# Create target directories if they don't exist
$dstJava = "$dst\java\orlando\leyva\thecheezery_orlandoleyva"
$dstTest = "$dstBase\app\src\androidTest\java\orlando\leyva\thecheezery_orlandoleyva"
$dstUnitTest = "$dstBase\app\src\test\java\orlando\leyva\thecheezery_orlandoleyva"

if (-not (Test-Path "$dst\res")) { New-Item -ItemType Directory -Path "$dst\res" -Force }
if (-not (Test-Path "$dstJava")) { New-Item -ItemType Directory -Path "$dstJava" -Force }
if (-not (Test-Path "$dstTest")) { New-Item -ItemType Directory -Path "$dstTest" -Force }
if (-not (Test-Path "$dstUnitTest")) { New-Item -ItemType Directory -Path "$dstUnitTest" -Force }

# Clean target resources and code
Remove-Item -Path "$dst\res\*" -Recurse -Force -ErrorAction SilentlyContinue
Remove-Item -Path "$dstJava\*" -Recurse -Force -ErrorAction SilentlyContinue
Remove-Item -Path "$dstTest\*" -Recurse -Force -ErrorAction SilentlyContinue
Remove-Item -Path "$dstUnitTest\*" -Recurse -Force -ErrorAction SilentlyContinue

# Copy resources
Copy-Item -Path "$src\res\*" -Destination "$dst\res" -Recurse -Force

# Copy java
$srcJava = "$src\java\orlando\leyva\thecheezery_orlandoleyva"
if (Test-Path "$srcJava") { Copy-Item -Path "$srcJava\*" -Destination "$dstJava" -Recurse -Force }

# Copy androidTest
$srcTest = "$srcBase\app\src\androidTest\java\orlando\leyva\thecheezery_orlandoleyva"
if (Test-Path "$srcTest") { Copy-Item -Path "$srcTest\*" -Destination "$dstTest" -Recurse -Force }

# Copy test
$srcUnitTest = "$srcBase\app\src\test\java\orlando\leyva\thecheezery_orlandoleyva"
if (Test-Path "$srcUnitTest") { Copy-Item -Path "$srcUnitTest\*" -Destination "$dstUnitTest" -Recurse -Force }

# Copy AndroidManifest
Copy-Item -Path "$src\AndroidManifest.xml" -Destination "$dst\AndroidManifest.xml" -Force

# Apply replacements to the entire app\src directory
$files = Get-ChildItem -Path "$dstBase\app\src" -Recurse -File

foreach ($f in $files) {
    if ($f.Extension -notin @(".kt", ".xml", ".txt", ".json", ".properties", ".gradle", ".pro")) { continue }

    $content = [System.IO.File]::ReadAllText($f.FullName)
    $newContent = $content

    $newContent = $newContent.Replace("orlando.leyva.thecheezery_orlandoleyva", "orlando.leyva.thecheezery_orlandoleyva")
    $newContent = $newContent.Replace("TheCheezery_OrlandoLeyva", "TheCheezery_OrlandoLeyva")
    
    $newContent = $newContent.Replace("TheCheezery", "TheCheezery")
    $newContent = $newContent.Replace("thecheezery", "thecheezery")
    $newContent = $newContent.Replace("THECHEEZERY", "THECHEEZERY")
    
    $newContent = $newContent.Replace("OrlandoLeyva", "OrlandoLeyva")
    $newContent = $newContent.Replace("orlandoleyva", "orlandoleyva")
    $newContent = $newContent.Replace("ORLANDOLEYVA", "ORLANDOLEYVA")
    
    $newContent = $newContent.Replace("The Cheezery", "The Cheezery")
    $newContent = $newContent.Replace("the cheezery", "the cheezery")

    $newContent = $newContent.Replace("Orlando", "Orlando")
    $newContent = $newContent.Replace("orlando", "orlando")
    $newContent = $newContent.Replace("ORLANDO", "ORLANDO")
    
    $newContent = $newContent.Replace("Leyva", "Leyva")
    $newContent = $newContent.Replace("leyva", "leyva")
    $newContent = $newContent.Replace("LEYVA", "LEYVA")

    if ($content -ne $newContent) {
        [System.IO.File]::WriteAllText($f.FullName, $newContent)
        Write-Host "Updated $($f.FullName)"
    }
}
Write-Host "Migration script completed."
