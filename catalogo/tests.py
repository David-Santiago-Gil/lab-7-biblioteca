from django.test import TestCase
from .models import Libro


class CatalogoTests(TestCase):
    def setUp(self):
        self.libro = Libro.objects.create(
            titulo="Cien años de soledad",
            autor="Gabriel García Márquez",
            isbn="978-0307474728",
            disponible=True,
        )

    def test_modelo_libro_str(self):
        self.assertEqual(str(self.libro), "Cien años de soledad - Gabriel García Márquez")

    def test_vista_inicio_biblioteca(self):
        response = self.client.get("/")
        self.assertEqual(response.status_code, 200)
        self.assertContains(response, "Sistema de Biblioteca Digital - BiblioADSO")

    def test_api_lista_libros(self):
        response = self.client.get("/api/libros/")
        self.assertEqual(response.status_code, 200)
        data = response.json()
        self.assertEqual(data["total_registros"], 1)
        self.assertEqual(data["libros"][0]["titulo"], "Cien años de soledad")
