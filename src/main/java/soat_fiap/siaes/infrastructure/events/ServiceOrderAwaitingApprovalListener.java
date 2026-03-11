package soat_fiap.siaes.infrastructure.events;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import soat_fiap.siaes.application.gateways.email.EmailSender;
import soat_fiap.siaes.application.gateways.user.UserGateway;

@Component
public class ServiceOrderAwaitingApprovalListener {

    private final EmailSender emailSender;
    private final ApprovalLinkBuilder approvalLinkBuilder;
    private final UserGateway userGateway;

    public ServiceOrderAwaitingApprovalListener(
            EmailSender emailSender,
            ApprovalLinkBuilder approvalLinkBuilder,
            UserGateway userGateway
    ) {
        this.emailSender = emailSender;
        this.approvalLinkBuilder = approvalLinkBuilder;
        this.userGateway = userGateway;
    }

    @EventListener
    public void onAwaitingApproval(ServiceOrderAwaitingApprovalEvent event) {
        try {
            var order = event.order();

            var user = userGateway.findById(order.getUserId());


            var link = approvalLinkBuilder.build(order.getId(), event.token());

            var subject = "OS aguardando aprovação";
            var body = "Olá, " + user.getName() + "! Tudo bem com você?\n\n"
                    + "Sua OS #" + order.getId() + " está aguardando aprovação para o serviço solicitado.\n\n"
                    + "Acesse o link para aprovar: " + link;

            emailSender.send(user.getEmail(), subject, body);

        } catch (Exception ex) {
            // Não deixa o e-mail derrubar o fluxo do status/evento.
            // Se quiser, aqui dá pra logar com Logger.
        }
    }
}
