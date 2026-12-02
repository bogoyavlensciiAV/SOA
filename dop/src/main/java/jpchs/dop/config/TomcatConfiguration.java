package jpchs.dop.config;

import org.apache.catalina.ha.session.DeltaManager;
import org.apache.catalina.ha.tcp.SimpleTcpCluster;
import org.apache.catalina.tribes.group.GroupChannel;
import org.apache.catalina.tribes.membership.StaticMember;
import org.apache.catalina.tribes.membership.StaticMembershipService;
import org.apache.catalina.tribes.transport.nio.NioReceiver;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.tomcat.servlet.TomcatServletWebServerFactory;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import static org.apache.catalina.tribes.Channel.DEFAULT;
import static org.apache.catalina.tribes.group.GroupChannel.*;

@Configuration
public class TomcatConfiguration {

    @Value("${cluster.port}")
    private int clusterPort;

    @Bean
    public WebServerFactoryCustomizer<TomcatServletWebServerFactory> tomcat() {
        return factory -> factory.addContextCustomizers(context -> {
            var cluster = new SimpleTcpCluster();

            cluster.setChannelStartOptions(DEFAULT);
            cluster.setChannelSendOptions(SEND_OPTIONS_DEFAULT);

            cluster.setManagerTemplate(new DeltaManager());

            var channel = new GroupChannel();

            var nioReceiver = new NioReceiver();
            nioReceiver.setAddress("127.0.0.1");
            nioReceiver.setPort(clusterPort);

            channel.setChannelReceiver(nioReceiver);

            var membership = new StaticMembershipService();

            membership.addStaticMember(
                    createMember(40836, (byte) 1)
            );

            membership.addStaticMember(
                    createMember(40837, (byte) 2)
            );

            channel.setMembershipService(membership);

            cluster.setChannel(channel);

            context.getParent().setCluster(cluster);

            context.setDistributable(true);
        });
    }

    private StaticMember createMember(int port, byte id) {
        var member = new StaticMember();

        member.setHost("127.0.0.1");
        member.setPort(port);

        var uniqueId = new byte[16];
        uniqueId[15] = id;

        member.setUniqueId(uniqueId);

        return member;
    }
}
