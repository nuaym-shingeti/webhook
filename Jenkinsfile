pipeline{
  agent any
  
    stages{
      stage('Checkout'){
        steps{
          checkout scm
        }
      }

      stage('Build'){
        steps{
          echo 'Compiling Java Application'
          bat 'javac app.java appTest.java'
        }
      }

      stage('Test'){
        steps{
          echo 'Executing automated tests'
          bat 'java -cp . appTest'
        }
      }

      stage('Running Application'){
        steps{
          echo 'Running Application'
          bat 'java -cp . app'
        }
      }
    }

    post{
      success {
        echo 'Pipeline running successfully'
      }
      failure {
        echo 'Pipeline failed'
      }
    }
  }
  
