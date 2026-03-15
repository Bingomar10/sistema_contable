
<%@page import="java.util.ArrayList"%>
<%@page import="Entidades.Cuentas"%>
<%@page import="ModeloDao.DaoCuenta"%>
<%
    DaoCuenta cuenta = new DaoCuenta();
    int cuentas = Integer.parseInt(request.getParameter("id"));
%>
<link rel="stylesheet" href="resources/bootstrap/css/bootstrap.min.css">
<link rel="stylesheet" href="resources/bootstrap/font-awesome/css/font-awesome.min.css">    
<link href="https://fonts.googleapis.com/css?family=Raleway:100,300,400,500" rel="stylesheet">
<!--validator-->
<link href="resources/bootstrapvalidator/dist/css/bootstrapValidator.min.css" rel="stylesheet" type="text/css"/>
<link href="resources/bootstrapvalidator/src/css/bootstrapValidator.css" rel="stylesheet" type="text/css"/>
<link href="resources/bootstrap/css/diseño.css" rel="stylesheet" type="text/css"/>
<link href="resources/tablas/datatables.net-bs/css/dataTables.bootstrap.min.css" rel="stylesheet" type="text/css"/>
<script src="resources/jquery/Formularios.js" type="text/javascript"></script>


<table   id="example1" class="table table-striped">
    <thead>
        <tr>
            <th>Cuenta</th>
            <th colspan="2">Descripcion</th>
            <th>Acciones</th>

        </tr>
    </thead>
    <tbody>
        <%
            for (Cuentas cl : cuenta.obtenerlistaCuenta(cuentas)) {
                if(cl.getNivel()>=3){
                    
                
        %>
        <tr class="tr1">
            
            <%
                if (cl.getRcuenta().equals("t")) {
            %>
            <td id="codigo"><%=cl.getCuenta() + " R"%></td>
            <%} else {
            %>
            <td id="codigo"><%=cl.getCuenta()%></td>
            <%}
            %>

            <td id="nombre"><%=cl.getNombre()%></td><td> <a  name="eliminar" class="btn btn-link  pull-right" disabled><span class="fa"></span>
                    <%
                        int a = cuenta.Cantidadhijos(cl.getCuenta()).size();
                    %> <%=a%>
                </a></td>

            <td id="cuen">
                <a name="agregar" id="idcuenta"  data-id="<%=cl.getCuenta()%>"  class="btn btn-primary"><span class="fa fa-plus"></span></a> 
            </td>
        </tr>
        <%}
            }


        %>
    </tbody>
</table>
<script>
    $(function () {
        $('#example1').DataTable()
        $('#example2').DataTable({
            'paging': true,
            'lengthChange': false,
            'searching': false,
            'ordering': true,
            'info': true,
            'autoWidth': false
        });
    });
</script>
<script src="resources/jquery/jquery-3.4.0.min.js" type="text/javascript"></script>
<script src="resources/bootstrap/js/bootstrap.min.js"></script>
<script src="resources/tablas/scrolltable.js" type="text/javascript"></script>

<!--validator-->
<script src="resources/bootstrapvalidator/dist/js/bootstrapValidator.min.js" type="text/javascript"></script>
<script src="resources/dist/js/validacionesformularios.js" type="text/javascript"></script>
<script src="resources/jquery/validacion.js" type="text/javascript"></script>
<!--sweet alert-->
<script src="resources/sweetalert-master/docs/assets/sweetalert/sweetalert.min.js" type="text/javascript"></script>
<script src="resources/tablas/datatables.net/js/jquery.dataTables.min.js" type="text/javascript"></script>
<script src="resources/tablas/datatables.net-bs/js/dataTables.bootstrap.min.js" type="text/javascript"></script>
<script src="resources/dist/js/diseño.js" type="text/javascript"></script>

