package jadx.tests.integration.conditions;

import jadx.tests.api.IntegrationTest;
import jadx.tests.api.extensions.profiles.TestProfile;
import jadx.tests.api.extensions.profiles.TestWithProfiles;

import static jadx.tests.api.utils.assertj.JadxAssertions.assertThat;

/**
 * Negation in the first part of a ternary condition should swap branches, not negate the result
 */
public class TestTernaryInverted extends IntegrationTest {

	public static class TestCls {
		public String test(boolean a, boolean b, boolean c) {
			return "r:" + ((a ? b : c) ? "yes" : "no");
		}

		public void check() {
			assertThat(test(true, true, false)).isEqualTo("r:yes");
			assertThat(test(true, false, true)).isEqualTo("r:no");
			assertThat(test(false, true, false)).isEqualTo("r:no");
			assertThat(test(false, false, true)).isEqualTo("r:yes");
		}
	}

	@TestWithProfiles({ TestProfile.DX_J8, TestProfile.D8_J11, TestProfile.JAVA8, TestProfile.JAVA11 })
	public void test() {
		assertThat(getClassNode(TestCls.class))
				.code()
				.containsOne("\"yes\"")
				.containsOne("\"no\"");
	}
}
