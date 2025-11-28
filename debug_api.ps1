$body = @{
    email = "saurabhpandey576@gmail.com"
    password = "password123"
} | ConvertTo-Json

try {
    $response = Invoke-RestMethod -Uri "http://localhost:8081/api/auth/login" -Method Post -Body $body -ContentType "application/json"
    $token = $response.accessToken
    
    $employees = Invoke-RestMethod -Uri "http://localhost:8081/api/faculties" -Method Get -Headers @{ Authorization = "Bearer $token" }
    
    # Print first employee details
    if ($employees.Count -gt 0) {
        Write-Output "First Employee:"
        $employees[0] | ConvertTo-Json -Depth 5
        
        Write-Output "`nDepartment Details:"
        $employees[0].department | ConvertTo-Json -Depth 5
    } else {
        Write-Output "No employees found"
    }
} catch {
    Write-Error $_.Exception.Message
}
