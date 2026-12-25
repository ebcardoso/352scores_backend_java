package com.spiegel.scores352.application.services;

import com.spiegel.scores352.application.dto.UserCreateDTO;
import com.spiegel.scores352.application.dto.UserDTO;
import com.spiegel.scores352.application.dto.UserUpdateDTO;
import com.spiegel.scores352.application.mapper.UserMapper;
import com.spiegel.scores352.domain.model.User;
import com.spiegel.scores352.domain.repository.UsersRepository;
import com.spiegel.scores352.infrastructure.exception.BusinessException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsersService {
    private final UsersRepository repository;
    private final UserMapper mapper;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UsersService(UsersRepository repository, UserMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public Page<UserDTO> listUsers(Pageable pageable) {
        return repository.findAll(pageable).map(mapper::toDto);
    }

    public UserDTO findUserById(Long id) {
        return mapper.toDto(findUser(id));
    }

    public UserDTO createUser(UserCreateDTO dto) {
        if (repository.existsByEmail(dto.getEmail())) {
            throw new BusinessException("Email is already in use");
        }

        User user = mapper.toEntity(dto);
        String password = dto.getPassword() == null ? user.getPassword() : dto.getPassword();
        user.setPassword(passwordEncoder.encode(password));
        return mapper.toDto(repository.save(user));
    }

    public UserDTO updateUser(Long id, UserUpdateDTO dto) {
        User user = findUser(id);

        if (dto.getEmail() != null && repository.existsByEmailAndIdNot(dto.getEmail(), id)) {
            throw new BusinessException("Email is already in use");
        }

        mapper.updateEntity(dto, user);
        return mapper.toDto(repository.save(user));
    }

    public UserDTO blockUser(Long id) {
        return setUserBlocked(id, true);
    }

    public UserDTO unblockUser(Long id) {
        return setUserBlocked(id, false);
    }

    public void deleteUser(Long id) {
        repository.delete(findUser(id));
    }

    // Private Methods
    private UserDTO setUserBlocked(Long id, boolean blocked) {
        User user = findUser(id);
        user.setBlocked(blocked);
        return mapper.toDto(repository.save(user));
    }

    private User findUser(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
    }
}
