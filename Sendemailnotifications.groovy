def call(String emailSbject,String emailBody,String recipients) {
    emailext(     
         subject: emailSubject,
        body: emailBody,
        to: recipients,
        mimiType: 'text/html'
        )
        echo "email sent with subject: ${emailSbject} to recipients: ${recipients}"
    }dir -Force