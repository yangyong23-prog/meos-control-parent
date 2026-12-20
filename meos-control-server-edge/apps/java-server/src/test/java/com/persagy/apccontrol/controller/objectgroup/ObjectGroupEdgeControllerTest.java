package com.persagy.apccontrol.controller.objectgroup;

import com.persagy.apccontrol.basic.config.GlobalControllerAdvice;
import com.persagy.apccontrol.basic.service.objectgroup.ObjectGroupService;
import org.junit.jupiter.api.Test;
import org.springframework.http.converter.json.JacksonJsonHttpMessageConverter;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import tools.jackson.databind.json.JsonMapper;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

/**
 * Verify that Spring MVC method validation permits a valid numeric group ID.
 *
 * @author JiYinchuan
 * @since v7.261102.0
 */
class ObjectGroupEdgeControllerTest {
    /**
     * Invoke the real deletion endpoint with a numeric ID.
     * @throws Exception on dispatch failure
     * @since v7.261102.0
     */
    @Test
    void deletesGroupWithNumericId() throws Exception {
        ObjectGroupService service = mock(ObjectGroupService.class);
        when(service.deleteGroup(123L, true)).thenReturn(true);
        // Direct mapper access is required to install the actual Jackson 3 HTTP converter.
        JsonMapper mapper = JsonMapper.builder().build();
        var mvc = MockMvcBuilders.standaloneSetup(new ObjectGroupEdgeController(service))
                .setControllerAdvice(new GlobalControllerAdvice())
                .setMessageConverters(new JacksonJsonHttpMessageConverter(mapper)).build();

        var result = mvc.perform(post("/objectGroup/deleteGroup/123")).andReturn();

        assertNull(result.getResolvedException());
        assertEquals("00000", mapper.readTree(result.getResponse().getContentAsString()).path("code").asString());
        verify(service).deleteGroup(123L, true);
    }
}
