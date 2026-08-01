# Sandbox Authentication API Tests

## Tool Used
- Postman

## Functional Test
- POST /api/v1/sandbox/auth
- Verifies:
  - Status Code = 200
  - Response contains auth_token

## Security Test
- Replay Attack
- Sends the same request twice.
- Expected Response:
  - 401 Unauthorized
  - or 409 Conflict

## Test Data Management
- API Key stored as Collection Variable
- Mock Resident ID stored as Collection Variable
- Auth Token stored dynamically after authentication
