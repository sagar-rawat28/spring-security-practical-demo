package in.strikes.springSecurityPracticalDemo.service;

import in.strikes.springSecurityPracticalDemo.entity.Role;
import in.strikes.springSecurityPracticalDemo.repository.RoleRepository;
import org.springframework.stereotype.Service;

@Service
public class RoleService {
    private RoleRepository roleRepository;
    public RoleService(RoleRepository roleRepository)
    {
        this.roleRepository=roleRepository;
    }
    public void addRole(Role role){
        roleRepository.save(role);
    }

}
