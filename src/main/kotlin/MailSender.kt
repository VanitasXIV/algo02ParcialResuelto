interface MailSender {
    fun enviarMail(para: String, asunto: String, cuerpo: String)
}