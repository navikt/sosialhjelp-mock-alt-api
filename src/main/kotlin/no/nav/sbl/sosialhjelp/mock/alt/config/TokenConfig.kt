package no.nav.sbl.sosialhjelp.mock.alt.config

import no.nav.security.mock.oauth2.MockOAuth2Server
import no.nav.security.mock.oauth2.OAuth2Config
import no.nav.security.mock.oauth2.token.DefaultOAuth2TokenCallback
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class TokenConfig {
    @Bean(destroyMethod = "shutdown")
    fun mockOAuth2Server(
        @Value("\${mock-oauth2-server.port}") port: Int,
    ): MockOAuth2Server =
        MockOAuth2Server(
            OAuth2Config(tokenCallbacks = setOf(DefaultOAuth2TokenCallback())),
        ).apply {
            start(port)
        }
}
