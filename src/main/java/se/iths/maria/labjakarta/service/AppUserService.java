package se.iths.maria.labjakarta.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import se.iths.maria.labjakarta.entity.AppUser;
import se.iths.maria.labjakarta.repository.AppUserRepository;

import java.util.List;

@ApplicationScoped
public class AppUserService {
    @Inject
    private AppUserRepository appUserRepository;

    @Transactional
    public AppUser saveAppUser(AppUser appUser) {
        return appUserRepository.save(appUser);
    }

    public List<AppUser> findAllAppUsers() {
        List<AppUser> appUsers = appUserRepository.findAll();
        return appUsers;
    }

}
