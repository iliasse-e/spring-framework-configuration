package fr.enterprise.app_config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "database")
public class DatabaseConfig {

  private String uri;
  private String login;
  private String password;

  // L’annotation précise que le préfixe est database. 
  // Donc Spring va rechercher la valeur pour les propriétés 
  // database.url, 
  // database.login 
  // et database.password 
  // qui sont bien présentes dans le fichier application.properties.

  public String getUri() {
    return uri;
  }

  public void setUri(String uri) {
    this.uri = uri;
  }

  public String getLogin() {
    return login;
  }

  public void setLogin(String login) {
    this.login = login;
  }

  public String getPassword() {
    return password;
  }

  public void setPassword(String password) {
    this.password = password;
  }
}