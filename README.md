
1.API: /movie/api/shows
  Curl: curl --location 'http://localhost:8080/movie/api/shows?movie=Bahubali&city=Bangalore&date=2026-03-22'
  Response: [{"id":1,"showDate":"2026-03-22","showTime":"10:30:00","movie":{"id":1,"name":"Bahubali"},"theatre":{"id":1,"name":"PVR-Elements Mall","city":"Bangalore"}},{"id":2,"showDate":"2026-03-22","showTime":"14:00:00","movie":{"id":1,"name":"Bahubali"},"theatre":{"id":1,"name":"PVR-Elements Mall","city":"Bangalore"}},{"id":3,"showDate":"2026-03-22","showTime":"18:30:00","movie":{"id":1,"name":"Bahubali"},"theatre":{"id":1,"name":"PVR-Elements Mall","city":"Bangalore"}}]

2.API:
  Curl: curl --location 'http://localhost:8080/movie/api/book' \
  --header 'Content-Type: application/json' \
  --data '{
      "showId": 1,
      "userName": "Vinodkumar",
      "seats": [
  "A1","A2","B1","B2"
      ]
  }'
  Response: {"id":1,"show":{"id":1,"showDate":"2026-03-22","showTime":"10:30:00","movie":{"id":1,"name":"Bahubali"},"theatre":{"id":1,"name":"PVR-Elements Mall","city":"Bangalore"}},"userName":"Vinodkumar","seats":["A1","A2","B1","B2"]}


