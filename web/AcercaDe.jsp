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
        <title>Acerca De</title>
    </head>
    <body>


        <%@include file="encabezado.jsp" %><%--para llamar al menu e Inculirlo en esta vista --%>
        <main class="page-content">
            <div id="page-wrapper">

                <div class="container-fluid"><br/>
                    <div class="row">
                        <div class="col-md-12">

                            <div class=" col-md-1"></div>
                            <div class="col-md-10 col-sm-12 col-xs-4">                     
                                <div class="panel panel-default">
                                    <div class="panel-heading">
                                        Acerca De
                                    </div>
                                    <div class="panel-body">


                                        <div class="bs-callout bs-callout-success">
                                            <h4>SISTEMAS CONTABLES </h4>
                                            <strong>SISTEMAS CONTABLES  </strong>Es un sistema desarrollado con los conocimientos adquiridos en la materia de sistemas contables SIC175 e implementados en este proyecto para poder ayudar en las finanzas de los negocios. 
                                        </div>

                                        <div class="bs-callout bs-callout-info">
                                            <h4>INTEGRANTES</h4>
                                            <div>CE18010 - Luis Eduardo Campos Escobar  </div> 
                                            <div>GA19033 - Irving Omar García Aguilar </div> 
                                            <div>LM15029 - Alexander Antonio Lopez Molina  </div> 
                                            <div>MM14132 - Victor salvador martinez morales  </div> 
                                          
                                        </div>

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
    <!--sweet alert-->
    <script src="resources/sweetalert-master/docs/assets/sweetalert/sweetalert.min.js" type="text/javascript"></script>
    <script src="resources/tablas/datatables.net/js/jquery.dataTables.min.js" type="text/javascript"></script>
    <script src="resources/tablas/datatables.net-bs/js/dataTables.bootstrap.min.js" type="text/javascript"></script>
    <script src="resources/dist/js/diseño.js" type="text/javascript"></script>
    <script src="resources/validacionesJS/validacionciclo.js" type="text/javascript"></script>



</body>
</html>

