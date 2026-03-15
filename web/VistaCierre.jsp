
<%@page import="java.text.DecimalFormatSymbols"%>
<%@page import="Entidades.EstadoDeResultados"%>
<%@page import="java.text.DecimalFormat"%>
<%@page import="java.util.Date"%>
<%@page import="Entidades.Dettransaccion"%>
<%@page import="Entidades.Transaccion"%>
<%@page import="java.math.BigDecimal"%>
<%@page import="Entidades.Cuentas"%>
<%@page import="java.util.ArrayList"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <%
        DecimalFormatSymbols simbolo = new DecimalFormatSymbols();
        simbolo.setDecimalSeparator('.');
        simbolo.setGroupingSeparator(',');
        DecimalFormat f = new DecimalFormat("###,##0.00", simbolo);
        
        EstadoDeResultados estResul = new EstadoDeResultados(BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO,
                BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO,
                BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO,
                BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO,
                BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO);
        int anchoCuent = 500;
        int altoCuent = 15;
        String sangria = "50px";

        if (request.getSession().getAttribute("estResul") != null) {
            estResul = (EstadoDeResultados) request.getSession().getAttribute("estResul");
        }
    %>

    <style>
        table td:nth-child(2) {<%-- alineando el texto de la segunda columna a la derecha --%>
            text-align: right;
          }
        table td:nth-child(3) {<%-- alineando el texto de la tercera columna a la derecha --%>
            text-align: right;
          }
    </style>
    
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>ESTADO DE RESULTADOS</title>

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

    </head>
    <body>
        <%@include file="encabezado.jsp" %><%--para llamar al menu e Inculirlo en esta vista --%>
        <main class="page-content">
            <div id="page-wrapper">
                <div class="container-fluid">
                    <div class="row">

                        <div class="col-md-12">
                            <div class="row">
                                <!--TABLA-->
                                <div class="col-md-12 col-xs-4">
                                    <!-- Advanced Tables -->

                                    <div class="panel panel-default">
                                        <div class="panel-heading">
                                            ESTADO DE RESULTADOS
                                        </div>
                                        <div class="panel-body">
                                            <div class="row">
                                                <div class="col-md-12">

                                                    <div class="col-md-6">
                                                        <form id="frm" method="post" action="calcEstResul.do" name="frmEstResult" >
                                                            <div class="form-group col-md-8 ">
                                                                <label for="inventFin">
                                                                    INVENTARIO FINAL
                                                                </label>
                                                                <input type="text"  id="inventFin" class="form-control" name="inventFin" id="inventFin" required/>
                                                            </div>
                                                            <br>
                                                            <button  type="submit" class="btn btn-primary"  name="calcular" id="calcular"><span class="fa fa-plus"></span>
                                                                Calcular
                                                            </button>

                                                        </form>
                                                    </div>
                                                    <div class="col-md-4"></div>
                                                    <div class="col-md-2">
                                                        <br>
                                                        <form id="frm2" method="post" action="geneCierCont.do" name="frmEstResult" >
                                                            <button  type="submit" class="btn btn-primary"  name="cerrar" id="calcular"><span class="fa fa-plus"></span>
                                                                Cerrar Ciclo
                                                            </button>
                                                        </form>

                                                    </div>




                                                    <table   id="example2" class="table table-striped">
                                                        
                                                        <tbody>
                                                            <tr>
                                                                <td WIDTH="<%=anchoCuent%>" HEIGHT="<%=altoCuent%>">(=) VENTAS:</td>
                                                                <td></td> 
                                                                <td><%=f.format(estResul.getVentas())%></td>
                                                            </tr>
                                                            <tr>
                                                                <td WIDTH="<%=anchoCuent%>" HEIGHT="<%=altoCuent%>">(-) REBAJAS SOBRE VENTAS: </td>
                                                                <td></td> 
                                                                <td><%=f.format(estResul.getRebVentas())%></td>
                                                            </tr>
                                                            <tr>
                                                                <td WIDTH="<%=anchoCuent%>" HEIGHT="<%=altoCuent%>">(-) DEVOLUCIONES SOBRE VENTAS: </td>
                                                                <td></td> 
                                                                <td><%=f.format(estResul.getDevVentas())%></td>
                                                            </tr>
                                                            <tr>
                                                                <td WIDTH="<%=anchoCuent%>" HEIGHT="<%=altoCuent%>">(=) VENTAS NETAS: </td>
                                                                <td></td> 
                                                                <td><%=f.format(estResul.getVentasNetas())%></td>
                                                            </tr>
                                                            <tr>
                                                                <td WIDTH="<%=anchoCuent%>" HEIGHT="<%=altoCuent%>">(-) COSTOS DE VENTAS: </td>
                                                                <td></td> 
                                                                <td><%=f.format(estResul.getCostoVentas())%></td>
                                                            </tr>

                                                            <tr>
                                                                <td style="padding-left:<%=sangria%>;" WIDTH="<%=anchoCuent%>" HEIGHT="<%=altoCuent%>">(=) COMPRAS:  </td>
                                                                <td><%=f.format(estResul.getCompras())%></td> 
                                                                <td></td>
                                                            </tr>
                                                            <tr>
                                                                <td style="padding-left:<%=sangria%>;" WIDTH="<%=anchoCuent%>" HEIGHT="<%=altoCuent%>">(+) GASTOS SOBRE COMPRAS:  </td>
                                                                <td><%=f.format(estResul.getGastoCompra())%></td> 
                                                                <td></td>
                                                            </tr>
                                                            <tr>
                                                                <td style="padding-left:<%=sangria%>;" WIDTH="<%=anchoCuent%>" HEIGHT="<%=altoCuent%>">(=) COMPRAS TOTALES:  </td>
                                                                <td><%=f.format(estResul.getComprasTotal())%></td> 
                                                                <td></td>
                                                            </tr>
                                                            <tr>
                                                                <td style="padding-left:<%=sangria%>;" WIDTH="<%=anchoCuent%>" HEIGHT="<%=altoCuent%>">(-) REBAJAS SOBRE COMPRAS: </td>
                                                                <td><%=f.format(estResul.getRebCompra())%></td> 
                                                                <td></td>
                                                            </tr>
                                                            <tr>
                                                                <td style="padding-left:<%=sangria%>;" WIDTH="<%=anchoCuent%>" HEIGHT="<%=altoCuent%>">(-) DEVOLUCIONES SOBRE COMPRAS: </td>
                                                                <td><%=f.format(estResul.getDevCompra())%></td> 
                                                                <td></td>
                                                            </tr>
                                                            <tr>
                                                                <td style="padding-left:<%=sangria%>;" WIDTH="<%=anchoCuent%>" HEIGHT="<%=altoCuent%>">(=) COMPRAS NETAS:  </td>
                                                                <td><%=f.format(estResul.getComprasNetas())%></td> 
                                                                <td></td>
                                                            </tr>
                                                            <tr>
                                                                <td style="padding-left:<%=sangria%>;" WIDTH="<%=anchoCuent%>" HEIGHT="<%=altoCuent%>">(+) INVENTARIO INICIAL: </td>
                                                                <td><%=f.format(estResul.getInventInicial())%></td> 
                                                                <td></td>
                                                            </tr>
                                                            <tr>
                                                                <td style="padding-left:<%=sangria%>;" WIDTH="<%=anchoCuent%>" HEIGHT="<%=altoCuent%>">(=) MERCADERIA DISPONIBLE: </td>
                                                                <td><%=f.format(estResul.getMercDisponible())%></td> 
                                                                <td></td>
                                                            </tr>
                                                            <tr>
                                                                <td style="padding-left:<%=sangria%>;" WIDTH="<%=anchoCuent%>" HEIGHT="<%=altoCuent%>">(-) INVENTARIO FINAL: </td>
                                                                <td><%=f.format(estResul.getInventFinal())%></td> 
                                                                <td></td>
                                                            </tr>

                                                            <tr>
                                                                <td WIDTH="<%=anchoCuent%>" HEIGHT="<%=altoCuent%>">(=) UTILIDAD BRUTA: </td>
                                                                <td></td> 
                                                                <td><%=f.format(estResul.getUtilidadBruta())%></td>
                                                            </tr>
                                                            <tr>
                                                                <td WIDTH="<%=anchoCuent%>" HEIGHT="<%=altoCuent%>">(-) GASTOS DE OPERACION: </td>
                                                                <td></td> 
                                                                <td><%=f.format(estResul.getGastoOperacion())%></td>
                                                            </tr>

                                                            <tr>
                                                                <td style="padding-left:<%=sangria%>;" WIDTH="<%=anchoCuent%>" HEIGHT="<%=altoCuent%>">(+) GASTOS DE VENTAS: </td>
                                                                <td><%=f.format(estResul.getGastoVenta())%></td> 
                                                                <td></td>
                                                            </tr>
                                                            <tr>
                                                                <td style="padding-left:<%=sangria%>;" WIDTH="<%=anchoCuent%>" HEIGHT="<%=altoCuent%>">(+) GASTOS DE ADMINISTRACIÓN: </td>
                                                                <td><%=f.format(estResul.getGastoAdmon())%></td> 
                                                                <td></td>
                                                            </tr>
                                                            <tr>
                                                                <td style="padding-left:<%=sangria%>;" WIDTH="<%=anchoCuent%>" HEIGHT="<%=altoCuent%>">(+) GASTOS FINANCIEROS: </td>
                                                                <td><%=f.format(estResul.getGastoFinanciero())%></td> 
                                                                <td></td>
                                                            </tr>

                                                            <tr>
                                                                <td WIDTH="<%=anchoCuent%>" HEIGHT="<%=altoCuent%>">(=) UTILIDAD DE OPERACION: </td>
                                                                <td></td> 
                                                                <td><%=f.format(estResul.getUtilOperacion())%></td>
                                                            </tr>
                                                            <tr>
                                                                <td WIDTH="<%=anchoCuent%>" HEIGHT="<%=altoCuent%>">(+) OTROS INGRESOS: </td>
                                                                <td></td> 
                                                                <td><%=f.format(estResul.getOtrosIngresos())%></td>
                                                            </tr>
                                                            <tr>
                                                                <td WIDTH="<%=anchoCuent%>" HEIGHT="<%=altoCuent%>">(-) OTROS GASTOS: </td>
                                                                <td></td> 
                                                                <td><%=f.format(estResul.getOtrosGastos())%></td>
                                                            </tr>
                                                            <tr>
                                                                <td WIDTH="<%=anchoCuent%>" HEIGHT="<%=altoCuent%>">(=) UTILIDAD ANTES DEL IMPUESTO Y RESERVA: </td>
                                                                <td></td> 
                                                                <td><%=f.format(estResul.getUtilAntImpReserv())%></td>
                                                            </tr>
                                                            <tr>
                                                                <td WIDTH="<%=anchoCuent%>" HEIGHT="<%=altoCuent%>">(-) RESERVA LEGAL 7%: </td>
                                                                <td></td> 
                                                                <td><%=f.format(estResul.getReservaLegal())%></td>
                                                            </tr>
                                                            <tr>
                                                                <td WIDTH="<%=anchoCuent%>" HEIGHT="<%=altoCuent%>">(=) UTILIDAD ANTES DEL IMPUESTO: </td>
                                                                <td></td> 
                                                                <td><%=f.format(estResul.getUtilAntImpuest())%></td>
                                                            </tr>
                                                            <% if (BigDecimal.valueOf(150000).compareTo(estResul.getVentas()) < 1) {%>
                                                            <tr>
                                                                <td WIDTH="<%=anchoCuent%>" HEIGHT="<%=altoCuent%>">(-) IMPUESTO SOBRE LA RENTA 30%: </td>
                                                                <td></td> 
                                                                <td><%=f.format(estResul.getImpRenta())%></td>
                                                            </tr>
                                                            <%} else {%>
                                                            <tr>
                                                                <td WIDTH="<%=anchoCuent%>" HEIGHT="<%=altoCuent%>">(-) IMPUESTO SOBRE LA RENTA 25%: </td>
                                                                <td></td> 
                                                                <td><%=f.format(estResul.getImpRenta())%></td>
                                                            </tr>
                                                            <%}%>
                                                            <tr>
                                                                <td WIDTH="<%=anchoCuent%>" HEIGHT="<%=altoCuent%>">(=) UTILIDAD DEL EJERCICIO: </td>
                                                                <td></td> 
                                                                <td><%=f.format(estResul.getUtilEjerc())%></td>
                                                            </tr>

                                                        </tbody>
                                                    </table>

                                                </div>
                                            </div>
                                        </div>

                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
        </main>


        <%@include file="footer.jsp" %>
        <!-- /#page-content-wrapper -->
        <script src="resources/jquery/jquery-3.4.0.min.js" type="text/javascript"></script>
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
        <script>
            $(function () {
                $('#example1').DataTable()
                $('#example2').DataTable({
                    'paging': false,
                    'lengthChange': false,
                    'searching': false,
                    'ordering': false,
                    'info': false,
                    'autoWidth': false
                });
            });

        </script>
    </body>
</html>