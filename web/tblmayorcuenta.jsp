
<%@page import="java.text.DecimalFormatSymbols"%>
<%@page import="java.math.RoundingMode"%>
<%@page import="java.math.BigDecimal"%>
<%@page import="java.text.DecimalFormat"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="Entidades.Dettransacciones"%>
<%@page import="ModeloDao.DaoDetalleTransacciones"%>
<%@page import="ModeloDao.DaoTrasaccion"%>
<%@page import="Entidades.Transaccion"%>
<%@page import="java.util.ArrayList"%>
<%@page import="Entidades.Cuentas"%>
<%@page import="ModeloDao.DaoCuenta"%>
<%
    DaoCuenta cuenta = new DaoCuenta();
    DaoTrasaccion daotra = new DaoTrasaccion();
    DaoDetalleTransacciones daodetalle = new DaoDetalleTransacciones();

    String cuentas = request.getParameter("codigo");
    if (cuentas.contains("R")) {
        cuentas = cuentas.substring(0, cuentas.length() - 2);
    }
    
    SimpleDateFormat data = new SimpleDateFormat("dd-MM-yyyy");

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



<table   id="example2" class="table table-striped">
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
            if (!cuentas.equals("")) {
                for (Dettransacciones det : daodetalle.obtenerlistaDetalleTransacciones(cuentas)) {
                    double CargoD = Double.parseDouble(String.valueOf(det.getCargo()));
                    double AbonoD = Double.parseDouble(String.valueOf(det.getAbono()));


        %>
        <tr class="tr1">


            <td id="fecha"><%=det.getTransaccion().getPartida()%></td>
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
            <%}


            %>
            <td id="saldo">$<%=formato.format(suma)%></td>
        </tr>
        <%}
            }%>
    </tbody>
</table>

<script>
    $(function () {
        $('#example1').DataTable()
        $('#example2').DataTable({
            'lengthChange': false,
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

