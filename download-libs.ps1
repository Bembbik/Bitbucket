# Скачивает Bootstrap 5, jQuery, библиотеки JSTL и драйвер PostgreSQL в папки проекта (запускать из папки musicians)
# PowerShell:  .\download-libs.ps1
$ErrorActionPreference = "Stop"
$web = "src\main\webapp"
New-Item -ItemType Directory -Force -Path "$web\css", "$web\js", "$web\WEB-INF\lib" | Out-Null
$files = @{
  "$web\css\bootstrap.min.css"      = "https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
  "$web\js\bootstrap.bundle.min.js" = "https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"
  "$web\js\jquery-3.6.4.js"         = "https://code.jquery.com/jquery-3.6.4.js"
  "$web\WEB-INF\lib\jakarta.servlet.jsp.jstl-api-3.0.0.jar" = "https://repo1.maven.org/maven2/jakarta/servlet/jsp/jstl/jakarta.servlet.jsp.jstl-api/3.0.0/jakarta.servlet.jsp.jstl-api-3.0.0.jar"
  "$web\WEB-INF\lib\jakarta.servlet.jsp.jstl-3.0.1.jar"     = "https://repo1.maven.org/maven2/org/glassfish/web/jakarta.servlet.jsp.jstl/3.0.1/jakarta.servlet.jsp.jstl-3.0.1.jar"
  "$web\WEB-INF\lib\postgresql-42.7.4.jar" = "https://repo1.maven.org/maven2/org/postgresql/postgresql/42.7.4/postgresql-42.7.4.jar"
}
foreach ($f in $files.GetEnumerator()) {
  Invoke-WebRequest -Uri $f.Value -OutFile $f.Key
  Write-Host "OK  $($f.Key)"
}
