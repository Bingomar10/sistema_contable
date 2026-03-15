<%@page import="java.util.Calendar"%>
<%@page import="ModeloDao.DaoCiclo"%>
<%@page import="Entidades.Ciclos"%>
<%@page import="ModeloDao.DaoCuenta"%>
<%@page import="java.util.ArrayList"%>
<%@page import="Entidades.Cuentas"%>
<%@page import="java.io.File"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <link rel="stylesheet" href="resources/bootstrap/css/bootstrap.min.css">
        <link rel="stylesheet" href="resources/bootstrap/font-awesome/css/font-awesome.min.css">    
        <link href="https://fonts.googleapis.com/css?family=Raleway:100,300,400,500" rel="stylesheet">
        <!--validator-->
        <link href="resources/bootstrapvalidator/dist/css/bootstrapValidator.min.css" rel="stylesheet" type="text/css"/>
        <link href="resources/bootstrapvalidator/src/css/bootstrapValidator.css" rel="stylesheet" type="text/css"/>
        <link href="resources/bootstrap/css/diseño.css" rel="stylesheet" type="text/css"/>
        <link href="resources/tablas/datatables.net-bs/css/dataTables.bootstrap.min.css" rel="stylesheet" type="text/css"/>
        <title>Apertura Ciclo</title>
    </head>
    <body>

        <%
            DaoCiclo daociclo = new DaoCiclo();

        %>
        <%@include file="encabezado.jsp" %><%--para llamar al menu e Inculirlo en esta vista --%>
        <main class="page-content">
            <div id="page-wrapper">

                <div class="container-fluid"><br/>
                    <form method="POST" action="consultar_libro_diario.jsp">
                        <div class="row">
                            <div class="col-md-12">
                                <div class=" col-md-1"></div>
                                <div class="col-md-10 col-sm-12 col-xs-4">                     
                                    <div class="panel panel-default">
                                        <div class="panel-heading">
                                            Apertura de Ciclo
                                        </div>
                                        <div class="panel-body">
                                            <%
                                                if (daociclo.ListaCiclos().size() == 0) {
                                            %>
                                            <div class="col-md-2"></div>
                                            <div class="form-group col-md-3">
                                                <label for="fecha">
                                                    Fecha Inicio
                                                </label>
                                                <input type="date" class="form-control" name="inicio" id="inicio"/>
                                            </div>
                                            <div class="form-group col-md-3 ">
                                                <label for="fecha">
                                                    Fecha Final 
                                                </label>

                                                <input type="date" class="form-control"  name="fin" id="fin"/>
                                            </div><br>
                                            <button type="button" class="btn btn-primary" id="btnapertura"><span class="fa fa-plus"></span>
                                                Aperturar
                                            </button>
                                            <%}%>


                                            <table    class="table table-striped">
                                                <thead>
                                                    <tr>
                                                        <th>N°</th>
                                                        <th>Fecha Inicio</th>
                                                        <th>Fecha Finalizacion</th>
                                                        <th>Balance General</th>
                                                        <th>Estado Resultados</th>
                                                        <th>Patidas Diarias</th>
                                                        <th>Libro Mayor</th>
                                                    </tr>
                                                </thead>
                                                <tbody>
                                                    <%
                                                        for (Ciclos ciclo : daociclo.ListaCiclosTodos()) {
                                                    %>
                                                    <tr>
                                                        <td><%=ciclo.getIdciclo()%></td>
                                                        <td><%=ciclo.getInicio()%></td>
                                                        <td><%=ciclo.getFin()%></td>
                                                       
                                                                <%
                                                                    if (ciclo.getCierre()) {
                                                                        Calendar calendar = Calendar.getInstance();
                                                                        calendar.setTime(ciclo.getFin());
                                                                        int fecha = calendar.get(Calendar.YEAR);
                                                                %>
                                                        <td><a name="balance" id="idcuenta" href="Reportes/BALANCE GENERAL 2023.pdf"  target="_blank" class="btn btn-info"><span class="fa fa-balance-scale"></span></a> </td>
                                                        
                                                        <td><a name="estado" id="idcuenta" href="Reportes/ESTADO DE RESULTADOS 2023.pdf" target="_blank" class="btn btn-info"><span  class="fa fa-bar-chart"  ></span></a> </td>
                                                        
                                                        <input type="hidden" name="id" value="<%=ciclo.getIdciclo()%>">
                                                         <%
                                                             String id;
                                                              id=request.getParameter("id");
                                                         %>
                                                         <td><button type="submit" name="patidasDiarias" target="_blank" class="btn btn-info"><span  class="fa  fa-file-text-o"  ></span></button> </td>
                                                         <td><button type="submit" name="libroMayor" target="_blank" class="btn btn-info"><span  class="fa fa-book"  ></span></button> </td>
                                                         
                                                     
                                                       <%}%>
                                                       </tr>
                                                <%}%>
                                                </tbody>
                                            </table>

                                            <%--
                                        <p>
                                            <button class="btn btn-primary" type="button" data-toggle="collapse" data-target="#collapseExample" aria-expanded="false" aria-controls="collapseExample">
                                               <span class="fa fa-undo"></span> Restaurar Ciclo
                                            </button>
                                        </p>


                                        <div class="alert alert-info form-group col-md-12 collapse" id="collapseExample">

                                            Desera restaurar el backup de el ciclo  <strong><%=daociclo.ListaCiclosTodosFecha().get(0).getIdciclo()%></strong> que comprende de la fecha :  <strong><%=daociclo.ListaCiclosTodosFecha().get(0).getInicio()%></strong> hasta  <strong><%=daociclo.ListaCiclosTodosFecha().get(0).getFin()%></strong>
                                            <form id="frm" method="post" action="ServletRestaurar" name="frmEstResult" >
                                                <button  type="submit" class="btn btn-primary"  name="calcular" id="calcular"><span class="fa fa-arrow-circle-down"></span>
                                                    Restaurar
                                                </button>
                                            </form>
                                        </div>
                                            --%>
                                        </div>

                                    </div>
                                </div>    
                            </div>
                        </div>
                    </form>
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
        <!--sweet alert-->
        <script src="resources/sweetalert-master/docs/assets/sweetalert/sweetalert.min.js" type="text/javascript"></script>
        <script src="resources/tablas/datatables.net/js/jquery.dataTables.min.js" type="text/javascript"></script>
        <script src="resources/tablas/datatables.net-bs/js/dataTables.bootstrap.min.js" type="text/javascript"></script>
        <script src="resources/dist/js/diseño.js" type="text/javascript"></script>
        <script src="resources/validacionesJS/validacionciclo.js" type="text/javascript"></script>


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
    </body>
</html>

