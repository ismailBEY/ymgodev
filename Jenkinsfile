pipeline {
    agent any

    environment {
        IMAGE_NAME = 'app-cicd-demo'
        CONTAINER_NAME = 'spring-boot-cicd-container'
    }

    stages {
        stage('Checkout') {
            steps {
                git url: 'https://github.com/ismailBEY/ymgodev.git', branch: 'main'
            }
        }

        stage('Docker Build') {
            steps {
                // Windows isletim sisteminde Jenkins calistigi icin 'bat' kullaniyoruz. 
                // Eger Linux Jenkins olsaydi 'sh' kullanilacakti.
                bat 'docker build -t %IMAGE_NAME% .'
            }
        }

        stage('Docker Stop & Remove Old Container') {
            steps {
                // Olası eski conteainer varsa temizlemek icin. Hata alsa bile durmamasi icin || exit 0 tarzi yapiliyor.
                catchError(buildResult: 'SUCCESS', stageResult: 'SUCCESS') {
                    bat 'docker stop %CONTAINER_NAME%'
                    bat 'docker rm %CONTAINER_NAME%'
                }
            }
        }

        stage('Docker Run') {
            steps {
                // -d arkaplanda calistirir, -p ile 8080'i makinenin 8081 portuna bagliyoruz
                bat 'docker run -d -p 8081:8080 --name %CONTAINER_NAME% %IMAGE_NAME%'
            }
        }
    }
}
