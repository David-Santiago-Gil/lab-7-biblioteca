from django.http import JsonResponse, HttpResponse
from .models import Libro

def inicio_biblioteca(request):
    html = """
    <div style="font-family: Arial; text-align: center; padding: 50px;">
        <h1>Sistema de Biblioteca Digital - BiblioADSO (Orquestado)</h1>
        <p>Backend Django + MySQL 8.0 + Docker Compose funcionando en red privada.</p>
        <p>
            <a href="/api/libros/">Consultar Libros en MySQL (JSON)</a> | 
            <a href="/admin/">Panel Administrativo Django</a>
        </p>
    </div>
    """
    return HttpResponse(html)

def lista_libros(request):
    libros = list(Libro.objects.values('id', 'titulo', 'autor', 'isbn', 'disponible'))
    return JsonResponse({
        "motor_bd": "MySQL 8.0 Contenerizado",
        "total_registros": len(libros),
        "libros": libros
    })
