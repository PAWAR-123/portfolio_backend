package vikas.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import vikas.Entity.Message;

public interface MessageRepository extends JpaRepository<Message, Long>
{
	
	
}