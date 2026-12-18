
pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                git branch: 'master',
                    url: 'https://github.com/Manoj-24june/employee-management.git'
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                sh 'mvn test'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('SonarQube-Server') {
                    sh '''
                        mvn org.sonarsource.scanner.maven:sonar-maven-plugin:5.2.0.4988:sonar \
                        -Dsonar.projectKey=employee-management \
                        -Dsonar.projectName="Employee Management"
                    '''
                }
            }
        }

        stage('Package') {
            steps {
                sh 'mvn package -DskipTests'
            }
        }

        stage('Deploy to Nexus') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'nexus-credentials',
                    usernameVariable: 'NEXUS_USER',
                    passwordVariable: 'NEXUS_PASS'
                )]) {
                    sh '''
                        set +x

                        SETTINGS_FILE="$WORKSPACE/nexus-settings.xml"
                        trap 'rm -f "$SETTINGS_FILE"' EXIT

                        python3 - <<'PY'
import os
import xml.sax.saxutils as saxutils

username = saxutils.escape(os.environ["NEXUS_USER"])
password = saxutils.escape(os.environ["NEXUS_PASS"])

settings = f"""<settings>
    <servers>
        <server>
            <id>nexus-releases</id>
            <username>{username}</username>
            <password>{password}</password>
        </server>
        <server>
            <id>nexus-snapshots</id>
            <username>{username}</username>
            <password>{password}</password>
        </server>
    </servers>
</settings>
"""

with open(os.environ["WORKSPACE"] + "/nexus-settings.xml", "w") as f:
    f.write(settings)
PY

                        mvn -s "$SETTINGS_FILE" deploy -DskipTests
                    '''
                }
            }
        }
    }

    post {
        success {
            echo 'Build, tests, SonarQube analysis and Nexus deployment completed successfully!'
            archiveArtifacts artifacts: 'target/*.jar',
                             excludes: '**/*.original',
                             fingerprint: true
        }

        failure {
            echo 'Pipeline failed. Check the console output.'
        }
    }
}
