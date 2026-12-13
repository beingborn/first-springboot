package gradle.hello_sping;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import gradle.hello_sping.repository.MemberRepository;
import gradle.hello_sping.repository.MemoryMemberRepository;
import gradle.hello_sping.service.MemberService;

@Configuration
public class SpringConfig {
	
	@Bean
	public MemberService memberService() {
		return new MemberService(memberRepository());
	}
	
	@Bean 
	public MemberRepository memberRepository() {
		return new MemoryMemberRepository();
	}
	
}
