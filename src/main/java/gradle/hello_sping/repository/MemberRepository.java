package gradle.hello_sping.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import gradle.hello_sping.domain.Member;

@Repository
public interface MemberRepository {
	Member save(Member member);
	Optional<Member> findById(Long id);
	Optional<Member> findByName(String name);
	List<Member> findAll();
}
