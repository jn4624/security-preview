# Security-preview

```terminaloutput
# 로그인
curl -i -X POST http://localhost:8080/api/v1/auth/login \
-H "Content-Type: application/json" \
-d '{"username": "testuser", "password":"testpass"}'

# 로그인 체크
curl -X GET http://localhost:8080/api/v1/check -H "Cookie: [JSESSIONID=로그인하면 생성되는 JSESSIONID 값]"

# 로그아웃
curl http://localhost:8080/api/v1/auth/logout -H "Cookie: [JSESSIONID=로그인하면 생성되는 JSESSIONID 값]"
```