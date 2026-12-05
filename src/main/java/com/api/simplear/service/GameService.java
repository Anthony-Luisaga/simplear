package com.api.simplear.service;

import com.api.simplear.entity.Game;
import com.api.simplear.repository.GameRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GameService {
    private final GameRepository gameRepository;

    public GameService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public Game findById(Long id) {
        return gameRepository.findById(id).orElse(null);
    }

    public List<Game> findAll() {
        return gameRepository.findAll();
    }

    public Game save(Game game) {
        return gameRepository.save(game);
    }

    public Game update(Long id, Game game) {
        Game existingGame = findById(id);

        existingGame.setTitle(game.getTitle());
        existingGame.setLocation(game.getLocation());
        existingGame.setOrganizer(game.getOrganizer());
        existingGame.setStartDate(game.getStartDate());
        existingGame.setEndDate(game.getEndDate());
        existingGame.setStartTime(game.getStartTime());
        existingGame.setEndTime(game.getEndTime());
        existingGame.setFee(game.getFee());
        existingGame.setDescription(game.getDescription());

        return gameRepository.save(existingGame);
    }

    public void delete(Long id) {
        Game existing = findById(id);
        gameRepository.delete(existing);
    }
}
