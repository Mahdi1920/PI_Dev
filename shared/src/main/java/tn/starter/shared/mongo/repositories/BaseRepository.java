package tn.starter.shared.mongo.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.NoRepositoryBean;
import tn.starter.shared.mongo.entities.BaseEntity;

@NoRepositoryBean
public interface BaseRepository<T extends BaseEntity,ID> extends MongoRepository<T,ID> {
}

