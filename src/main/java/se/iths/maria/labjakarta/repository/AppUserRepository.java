package se.iths.maria.labjakarta.repository;

import se.iths.maria.labjakarta.entity.AppUser;

import java.util.List;

public interface AppUserRepository {

    AppUser save(AppUser user);

    List<AppUser> findAll();
}
