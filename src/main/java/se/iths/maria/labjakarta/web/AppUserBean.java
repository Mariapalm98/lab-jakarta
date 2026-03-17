package se.iths.maria.labjakarta.web;

import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import se.iths.maria.labjakarta.entity.AppUser;
import se.iths.maria.labjakarta.service.AppUserService;

import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class AppUserBean implements Serializable {
    private String username;
    private String password;

    @Inject
    private AppUserService appUserService;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<AppUser> getAppUsers() {
        return appUserService.findAllAppUsers();
    }

    public void saveAppUser() {
        AppUser appUser = new AppUser();
        appUser.setUsername(username);
        appUser.setPassword(password);

        appUserService.saveAppUser(appUser);

    }
}
