
<%@page import="java.text.DecimalFormatSymbols"%>
<%@page import="java.text.DecimalFormat"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="ModeloDao.DaoDetalleTransacciones"%>
<%@page import="Entidades.Dettransacciones"%>
<%@page import="ModeloDao.DaoTrasaccion"%>
<%@page import="Entidades.Transaccion"%>
<%@page import="java.util.ArrayList"%>
<%@page import="Entidades.Cuentas"%>
<%@page import="ModeloDao.DaoCuenta"%>
<%
    DaoCuenta cuenta = new DaoCuenta();
    DaoTrasaccion daotra = new DaoTrasaccion();
    DaoDetalleTransacciones daodetalle = new DaoDetalleTransacciones();
    String inicio = request.getParameter("inicio");
    String fin = inicio.substring(1, 2);
    inicio = inicio.substring(0, 1);

    SimpleDateFormat data = new SimpleDateFormat("dd-MM-yyyy");
%>

<link rel="stylesheet" href="resources/bootstrap/css/bootstrap.min.css">
<link rel="stylesheet" href="resources/bootstrap/font-awesome/css/font-awesome.min.css">  
<link href="resources/bootstrapvalidator/dist/css/bootstrapValidator.css" rel="stylesheet" type="text/css"/>
<link href="resources/bootstrapvalidator/dist/css/bootstrapValidator.min.css" rel="stylesheet" type="text/css"/>
<link href="resources/bootstrapvalidator/src/css/bootstrapValidator.css" rel="stylesheet" type="text/css"/>
<link href="https://fonts.googleapis.com/css?family=Raleway:100,300,400,500" rel="stylesheet">
<!--validator-->
<script src="resources/bootstrapvalidator/src/js/bootstrapValidator.js" type="text/javascript"></script>
<link href="resources/bootstrapvalidator/dist/css/bootstrapValidator.min.css" rel="stylesheet" type="text/css"/>
<link href="resources/bootstrapvalidator/src/css/bootstrapValidator.css" rel="stylesheet" type="text/css"/>
<link href="resources/bootstrapvalidator/dist/css/bootstrapValidator.css" rel="stylesheet" type="text/css"/>
<link href="resources/bootstrapvalidator/dist/css/bootstrapValidator.min.css" rel="stylesheet" type="text/css"/>
<link href="resources/bootstrap/css/diseño.css" rel="stylesheet" type="text/css"/>
<link href="resources/tablas/datatables.net-bs/css/dataTables.bootstrap.min.css" rel="stylesheet" type="text/css"/>

<%    int folio = 0;
    for (Cuentas elem : cuenta.obtenerlistaCuentasmayor(inicio, fin)) {
        if (daodetalle.obtenerlistaDetalleTransacciones(elem.getCuenta()).size() != 0) {

            folio++;
%>

<div class="alert alert-info form-group col-md-12" role="alert">
    <div class="col-md-2">
        <label><a class="alert-info">Codigo :  </a>&nbsp;<%=elem.getCuenta()%> </label>
    </div>
    <div class="col-md-3">
        <label><a  class="alert-info">Cuenta :</a>&nbsp;<%=elem.getNombre()%></label>
    </div>
    <div class="col-md-7">
        <label style=" margin-left: 50rem"><a class="alert-info">Folio :</a>&nbsp;<%=folio%></label>
    </div>


</div>

<table    class="table table-striped">
    <thead>
        <tr>
            <th>N° Partida</th> 
            <th>Fecha</th>
            <th>Concepto</th>
            <th>Debe</th>
            <th>Haber</th>
            <th>Saldo</th>
        </tr>
    </thead>
    <tbody>

        <%                double suma = 0;
            DecimalFormatSymbols simbolo = new DecimalFormatSymbols();
            simbolo.setDecimalSeparator('.');
            simbolo.setGroupingSeparator(',');
            DecimalFormat formato = new DecimalFormat("###,##0.00", simbolo);
            
            for (Dettransacciones det : daodetalle.obtenerlistaDetalleTransacciones(elem.getCuenta())) {
                double CargoD = Double.parseDouble(String.valueOf(det.getCargo()));
                double AbonoD = Double.parseDouble(String.valueOf(det.getAbono()));


        %>
        <tr class="tr1">

            
            <td ><%=det.getTransaccion().getPartida()%></td>
            <td id="fecha"><%=data.format(det.getTransaccion().getFecha())%></td>
            <td id="concepto"><%=det.getTransaccion().getDescripcion()%></td>

            <%

                if (CargoD != 0) {
            %>
            <td id="debe">$<%=formato.format(det.getCargo())%></td>
            <%} else {%>
            <td id="debe"><%=""%></td>
            <%}%>


            <%
                if (AbonoD != 0) {
            %>
            <td id="haber">$<%=formato.format(det.getAbono())%></td>
            <%} else {%>
            <td id="haber"><%=""%></td>
            <%}%>

            <%
                if (det.getCuentas().getSaldo().equals("DEUDORA")) {
            %>

            <%
                if (CargoD != 0) {
                    suma += CargoD;
            %>
            <%} else if (AbonoD != 0) {
                suma -= AbonoD;
            %>
            <%}%>

            <%
            } else if (det.getCuentas().getSaldo().equals("ACREEDORA")) {
            %>
            <%
                if (AbonoD != 0) {
                    suma += AbonoD;
            %>
            <%} else if (CargoD != 0) {
                suma -= CargoD;
            %>
            <%}%>
            <%}%>
            <td id="saldo">$<%=formato.format(suma)%></td>
        </tr>
        <%}%>
    </tbody>
</table>



<%}
    }%>


<script>
    $(function () {
        $('#example1').DataTable()
        $('#example2').DataTable({
            'paging': true,
            'lengthChange': false,
            'searching': false,
            'ordering': false,
            'info': false,
            'autoWidth': false
        });
    });
</script>
<<script src="resources/jquery/jquery-3.4.0.min.js" type="text/javascript"></script>
<script src="resources/bootstrap/js/bootstrap.min.js"></script>
<script src="resources/tablas/scrolltable.js" type="text/javascript"></script>

<!--validator-->
<script src="resources/bootstrapvalidator/dist/js/bootstrapValidator.min.js" type="text/javascript"></script>
<script src="resources/dist/js/validacionesformularios.js" type="text/javascript"></script>
<script src="resources/bootstrapvalidator/dist/js/bootstrapValidator.js" type="text/javascript"></script>
<script src="resources/bootstrapvalidator/dist/js/bootstrapValidator.min.js" type="text/javascript"></script>
<script src="resources/bootstrapvalidator/src/js/bootstrapValidator.js" type="text/javascript"></script>
<!--sweet alert-->
<script src="resources/sweetalert-master/docs/assets/sweetalert/sweetalert.min.js" type="text/javascript"></script>
<script src="resources/tablas/datatables.net/js/jquery.dataTables.min.js" type="text/javascript"></script>
<script src="resources/tablas/datatables.net-bs/js/dataTables.bootstrap.min.js" type="text/javascript"></script>
<script src="resources/dist/js/diseño.js" type="text/javascript"></script>
<script src="resources/validacionesJS/validacion.js" type="text/javascript"></script>
<script src="resources/jquery/Formularios.js" type="text/javascript"></script>

