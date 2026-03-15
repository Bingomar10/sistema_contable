<%@page import="Entidades.Login"%>
<%@include file="Menu.jsp"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>

    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Configuracion</title>
        <link href="assets/css/bootstrap.css" rel="stylesheet" />
        <!-- FontAwesome Styles-->
        <link rel="stylesheet" href="https://use.fontawesome.com/releases/v5.11.2/css/all.css">
        <link rel="stylesheet" href="https://use.fontawesome.com/releases/v5.11.2/css/v4-shims.css">
        <!-- Custom Styles-->
        <link href="assets/css/custom-styles.css" rel="stylesheet" />
        <!-- Google Fonts-->
        <link href='http://fonts.googleapis.com/css?family=Open+Sans' rel='stylesheet' type='text/css' />
        <%            Login user = (Login) request.getAttribute("usuario");

        %>
    </head>
    <body>

        <!-- /. NAV SIDE  -->
        <div id="page-wrapper" >
            <div class="container-fluid">
                <div class="header"> 
                    <h1 class="page-header">
                        Configuración de Cuenta <small></small>
                    </h1>
                    <ol class="breadcrumb">
                        <li><a href="Menu.jsp">Inicio</a></li>
                        <li class="active">Usuario</li>
                    </ol> 

                </div>

                <div id="page-inner"> 
                    <div class="row">
                        <div class="col-lg-12">
                            <div class="panel panel-default">
                                <div class="panel-heading">
                                    Información de Personal
                                </div>

                                <!-- Nombre -->
                                <div class="panel-body">
                                    <div class="row">
                                        <div class="col-lg-6">
                                            <form role="form">
                                                <fieldset>

                                                    <label>Nombre</label>
                                                    <div class="form-group">
                                                        <p class="form-control-static"><%=user.getNombre()+" "+user.getApellido()%><a href="Modificadores/Nombre.jsp"  class="btn btn-link" style="color: #859FA8"><i class="fas fa-edit"></i> Editar</a></p>
                                                    </div>
                                                </fieldset>
                                            </form>
                                        </div>

                                        <div class="col-lg-6">
                                            <form role="form">

                                                <div class="form-group">
                                                    <label>Correo Electrónico</label>
                                                    <p class="form-control-static"><%=user.getEmail()%><button type="submit" class="btn btn-link" style="color: #859FA8"><i class="fas fa-edit"></i> Editar</button></p>
                                                </div>
                                            </form>
                                        </div>

                                    </div>

                                    <!-- /.col-lg-6 (nested) -->
                                </div>
                                <!-- /.row (nested) -->
                            </div>
                            <!-- /.panel-body -->
                        </div>
                        <!-- /.panel -->
                    </div>
                    <!-- /.col-lg-12 -->



                    <div class="col-lg-12">
                        <div class="panel panel-default">
                            <div class="panel-heading">
                                Seguridad e Inicio de Sesión
                            </div>
                            <div class="panel-body">
                                <div class="row">
                                    <div class="col-lg-6">
                                        <form role="form">
                                            <br/>
                                            <label>Usuario</label>
                                            <div class="form-group">
                                                <p class="form-control-static"><%=user.getUsuario()%><button type="submit" class="btn btn-link" style="color: #859FA8"><i class="fas fa-edit"></i> Editar</button></p>
                                            </div>


                                        </form>
                                    </div>
                                    <!-- /.col-lg-6 (nested) -->
                                    <div class="col-lg-6">

                                        <form role="form">
                                            <fieldset>
                                                <br/>
                                                <label>Contraseña</label>
                                                <div class="form-group">
                                                    <p class="form-control-static">Se recomienda cambiar la contraseña periodicamente
                                                        para mayor seguridad.</p>
                                                    <button type="submit" class="btn btn-link" style="color: #859FA8"><i class="fas fa-edit"></i> Editar</button>
                                                </div>



                                            </fieldset>
                                        </form>
                                    </div>

                                </div>
                                <!-- /.panel-body -->
                            </div>
                            <!-- /.panel -->
                        </div>
                        <!-- /.col-lg-12 -->


                    </div>
                </div>
            </div>
            <footer><p>Todos los derechos reservados Sistemas Contables 2019</p></footer>
        </div>
    </div>   
</div>
</body>
</html>
