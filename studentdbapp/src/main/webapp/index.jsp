<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Student App</title>
</head>
<body>
  <center>
    <div>
      <h2>Student App</h2>

  <button type="button" id="btnJs">View</button>
  <button type="button" id="btnJsadd">Add</button>
  <button type="button" id="btnJsdelete">Delete</button>
  <button type="button" id="btnJsupdate">Update</button>

    </div>
  </center>

  <script>
    document.getElementById('btnJs').addEventListener('click', function () {
      window.location.href = '<%= request.getContextPath() %>/students';
    });

    document.getElementById('btnJsadd').addEventListener('click', function () {
      window.location.href = '<%= request.getContextPath() %>/addStudent.jsp';
    });

    document.getElementById('btnJsdelete').addEventListener('click', function () {
        window.location.href = '<%= request.getContextPath() %>/delStudent.jsp';

    });

    document.getElementById('btnJsupdate').addEventListener('click', function () {
        window.location.href = '<%= request.getContextPath() %>/updateStudent.jsp';

    });

    
  </script>
</body>
</html>