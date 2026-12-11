package org.formation.coffeemachine2.service;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.formation.coffeemachine2.dto.CoffeeCreateDto;
import org.formation.coffeemachine2.dto.CoffeeDto;
import org.formation.coffeemachine2.dto.CoffeeUpdateDto;
import org.formation.coffeemachine2.entity.Coffee;
import org.formation.coffeemachine2.mapper.CoffeeMapper;
import org.formation.coffeemachine2.repository.CoffeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CoffeeServiceImpl implements CoffeeService{

    private final CoffeeRepository repository;
    private final CoffeeMapper mapper;

    @PostConstruct
    void initDB(){
        repository.saveAll(
                List.of(
                        new Coffee("Iced Latte", 95),
                        new Coffee("Dark Coffee", 50),
                        new Coffee("Caca coffee", 320)
                )
        );
    }

    @Override
    public List<CoffeeDto> allCoffees(){
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    public Optional<CoffeeDto> oneCoffee(Long id){
        return repository.findById(id).map(mapper::toDto);
    }

    @Override
    public CoffeeDto create(CoffeeCreateDto dto){
        Coffee entity = mapper.toEntity(dto);
        Coffee saved = repository.save(entity);
        return  mapper.toDto(saved);
    }

    @Override
    public Optional<CoffeeDto> update(Long id, CoffeeUpdateDto dto){
        return repository.findById(id).map(existing -> {
            mapper.updateEntity(existing, dto);
            return mapper.toDto(existing);
        });
    }

}
