Set-Location "C:\Users\fergie\Desktop\soa4\soa-microsesrvices"
docker compose build mule --progress=plain
docker compose up -d mule
Write-Host "Mule rebuild and restart completed"
