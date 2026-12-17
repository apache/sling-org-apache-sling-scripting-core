/*
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */
package org.apache.sling.scripting.core.servlet;

import java.io.IOException;

import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

public class CaptureJakartaResponseWrapperTest {

    @Test
    public void testFlushBeforeGetWriter() throws IOException {
        HttpServletResponse response = mock(HttpServletResponse.class);
        CaptureJakartaResponseWrapper wrapper = new CaptureJakartaResponseWrapper(response);

        wrapper.flushBuffer();
        verifyNoInteractions(response);

        wrapper.getWriter().write("captured");
        wrapper.flushBuffer();

        assertEquals("captured", wrapper.getCapturedCharacterResponse());
        verifyNoInteractions(response);
    }

    @Test
    public void testFlushBeforeGetOutputStream() throws IOException {
        HttpServletResponse response = mock(HttpServletResponse.class);
        ServletOutputStream outputStream = mock(ServletOutputStream.class);
        when(response.getOutputStream()).thenReturn(outputStream);
        CaptureJakartaResponseWrapper wrapper = new CaptureJakartaResponseWrapper(response);

        wrapper.flushBuffer();
        verifyNoInteractions(response);

        assertSame(outputStream, wrapper.getOutputStream());
        wrapper.flushBuffer();

        verify(outputStream).flush();
    }
}
