package gradle.hello_sping.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import gradle.hello_sping.domain.Member;
import gradle.hello_sping.repository.MemberRepository;

@Service
public class MemberService {
	
	private final MemberRepository memberRepository;
	
	@Autowired
	public MemberService(MemberRepository memberRepository) {
		this.memberRepository = memberRepository;
	}
	
	/* 회원 가입 */
	public Long join(Member member) {
		validateDuplicateMember(member); // 중복 회원 검증
		
		memberRepository.save(member);
		return member.getId();
	}
	
	private void validateDuplicateMember(Member member) {
		// 같은 이름이 있는 중복 회원 X 
		Optional<Member> result = memberRepository.findByName(member.getName());
		
		result.ifPresent(m -> {
			throw new IllegalStateException("이미 존재하는 회원입니다.");
		});
				
		/* 예전 개발 => if (null) 분기를 통해 적용, but 요즘은 Optional 이라는 타입이 있기 때문에 위처럼 할 수 있다. */
	}
	
	/* 전체 회원 조회 */
	public List<Member> findMembers() {
		return memberRepository.findAll();
	}
	
	/* 회원 한명 조회 */
	public Optional<Member> findOne(Long memberId) {
		return memberRepository.findById(memberId);
	}
}
