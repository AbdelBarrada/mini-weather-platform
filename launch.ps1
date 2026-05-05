$services = @("eureka-server", "city-service", "weather-service", "alert-service", "history-service", "dashboard-service")

foreach ($service in $services) {
    Write-Host "Starting $service..."
    Start-Process -FilePath "cmd.exe" -ArgumentList "/k mvn spring-boot:run" -WorkingDirectory "c:\Users\abarr\Desktop\j2e\$service"
    # Wait for a few seconds to allow eureka-server to start first, and space out the other startups
    Start-Sleep -Seconds 10
}
Write-Host "All services have been launched in separate windows!"
