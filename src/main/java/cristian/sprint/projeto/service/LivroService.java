package cristian.sprint.projeto.service;

import cristian.sprint.projeto.entity.Livro;
import cristian.sprint.projeto.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class LivroService {
    @Autowired
    private LivroRepository repository;

    public Livro create(Livro obj){
        return repository.save(obj);
    }

    public void delete(Long id){
        repository.deleteById(id);
    }

    public Livro getId(Long id){
        Optional<Livro> obj = repository.findById(id);
        return obj.get();
    }

    public List<Livro> getAll(){
        return repository.findAll();
    }

    public Livro update(Livro obj){
        Optional<Livro> newObj = repository.findById(obj.getId());
        updateLivro(newObj, obj);
        return repository.save(newObj.get());
    }

    public void updateLivro(Optional<Livro> newObj, Livro obj){
        newObj.get().setNome(obj.getNome());
    }


}
