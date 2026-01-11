<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Update Event</title>

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background-color: #f4f6f9;
        }
        .card {
            border: none;
            border-radius: 12px;
            box-shadow: 0 10px 25px rgba(0,0,0,0.08);
        }
        .form-label {
            font-weight: 500;
        }
    </style>
</head>
<body>

<div class="container d-flex justify-content-center align-items-center" style="min-height: 100vh;">

    <div class="col-md-6">

        <div class="card p-4">

            <h4 class="text-center mb-4 text-warning fw-bold">
                ✏️ Update Event Details
            </h4>

            <form action="finalUpdateEvent" method="post">

                <!-- Hidden ID -->
                <input type="hidden" name="eventid" value="${event.eventid}" />

                <div class="mb-3">
                    <label class="form-label">Event Name</label>
                    <input type="text"
                           name="name"
                           class="form-control"
                           value="${event.name}"
                           placeholder="Enter event name"
                           required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Event Date</label>
                    <input type="date"
                           name="eventdate"
                           class="form-control"
                           value="${event.eventdate}"
                           required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Venue</label>
                    <input type="text"
                           name="venue"
                           class="form-control"
                           value="${event.venue}"
                           placeholder="Enter venue"
                           required>
                </div>

                <div class="mb-4">
                    <label class="form-label">Capacity</label>
                    <input type="number"
                           name="capacity"
                           class="form-control"
                           value="${event.capacity}"
                           placeholder="Enter capacity"
                           required>
                </div>

                <div class="d-flex justify-content-between">
                    <a href="viewEvents" class="btn btn-outline-secondary">
                        Cancel
                    </a>

                    <button type="submit" class="btn btn-warning px-4">
                        Update Event
                    </button>
                </div>

            </form>

        </div>

    </div>

</div>

</body>
</html>
