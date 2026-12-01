from django.contrib import admin
from django.urls import path
from catalogo.views import inicio_biblioteca, lista_libros

urlpatterns = [
    path('admin/', admin.site.urls),
    path('', inicio_biblioteca),
    path('api/libros/', lista_libros),
]
