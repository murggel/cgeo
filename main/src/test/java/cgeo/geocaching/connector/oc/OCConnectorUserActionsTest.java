package cgeo.geocaching.connector.oc;

import cgeo.geocaching.R;
import cgeo.geocaching.connector.UserAction;
import cgeo.geocaching.test.mock.ConfigurableMockedCache;

import java.util.ArrayList;
import java.util.List;

import org.junit.Test;
import static org.assertj.core.api.Java6Assertions.assertThat;

public class OCConnectorUserActionsTest {

    @Test
    public void logAuthorWithIdCanBeContacted() {
        assertThat(actionsFor("someUser", "12345")).contains(R.string.user_menu_open_browser, R.string.user_menu_send_message);
    }

    @Test
    public void idAsUserNameIsStillSupported() {
        assertThat(actionsFor("12345", "")).contains(R.string.user_menu_open_browser, R.string.user_menu_send_message);
    }

    @Test
    public void withoutIdThereIsNoContactAction() {
        assertThat(actionsFor("someUser", "")).doesNotContain(R.string.user_menu_open_browser, R.string.user_menu_send_message);
    }

    private static List<Integer> actionsFor(final String userName, final String userGuid) {
        final List<Integer> ids = new ArrayList<>();
        final UserAction.UAContext user = new UserAction.UAContext(userName, userName, userGuid, "OC1234");
        for (final UserAction action : new ConfigurableMockedCache("OC1234").getConnector().getUserActions(user)) {
            ids.add(action.displayResourceId);
        }
        return ids;
    }
}
