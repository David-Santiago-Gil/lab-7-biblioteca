pipeline {
    agent any

    environment {
        NOMBRE_PROYECTO = "Lab7_Biblioteca_ADSO"
        USE_SQLITE = "1"
    }

    stages {
        stage('Checkout') {
            steps {
                echo "========== 1. CHECKOUT Y AUDITORÍA DE CÓDIGO (${NOMBRE_PROYECTO}) =========="
                checkout scm
                sh '''
                    ls -la
                    test -d "selenium-tests"
                    test -f "selenium-tests/pom.xml"
                    echo "Repositorio y suite Selenium verificados correctamente."
                '''
            }
        }

        stage('Backend Unit Tests') {
            steps {
                echo "========== 2. PRUEBAS UNITARIAS Y SINTAXIS DE BACKEND =========="
                sh '''
                    if [ -f "manage.py" ]; then
                        python3 -m venv venv_ci
                        . venv_ci/bin/activate
                        pip install --quiet -r requirements.txt
                        python manage.py makemigrations --noinput
                        python manage.py test
                    else
                        echo "🔍 Validando sintaxis de archivos Python del proyecto..."
                        find . -name "*.py" -not -path "./.git/*" -exec python3 -m py_compile {} +
                        echo "Validación de sintaxis Python superada."
                    fi
                '''
            }
        }

        stage('Selenium E2E Tests') {
            steps {
                echo "========== 3. EJECUCIÓN DESATENDIDA DE SELENIUM (HEADLESS MODE) =========="
                sh '''
                    . venv_ci/bin/activate
                    python manage.py makemigrations --noinput
                    python manage.py migrate --noinput
                    python manage.py runserver 127.0.0.1:8000 --noreload > /tmp/django_ci.log 2>&1 &
                    SERVER_PID=$!
                    trap "kill $SERVER_PID 2>/dev/null || true" EXIT

                    for i in $(seq 1 15); do
                        if curl -s http://127.0.0.1:8000 >/dev/null; then
                            break
                        fi
                        sleep 1
                    done

                    cd selenium-tests
                    mvn clean test -Dtest=BibliotecaTest,FormTest
                '''
            }
        }
    }

    post {
        success {
            echo "[QUALITY GATE SUPERADO]: Las pruebas de backend y Selenium E2E pasaron en VERDE."
        }
        failure {
            echo "[QUALITY GATE FALLIDO]: Se detectó un error. Integración abortada."
        }
        always {
            echo "Guardando registros y reportes de JUnit/Maven (Post Actions)..."
            sh '''
                mkdir -p reportes_ci
                echo "Build #${BUILD_NUMBER} | Proyecto: ${NOMBRE_PROYECTO} | Rama: ${GIT_BRANCH}" > reportes_ci/resumen_ejecucion.txt
            '''
            archiveArtifacts artifacts: 'reportes_ci/**, selenium-tests/target/surefire-reports/**', allowEmptyArchive: true
        }
    }
}
