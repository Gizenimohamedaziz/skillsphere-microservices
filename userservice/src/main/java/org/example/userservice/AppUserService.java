package org.example.userservice;

import java.util.List;

public interface AppUserService {
    AppUser create(AppUser user);
    List<AppUser> getAll();
    AppUser getById(Long id);
    AppUser update(Long id, AppUser user);
    void delete(Long id);
}