/*
 * See the NOTICE file distributed with this work for additional
 * information regarding copyright ownership.
 *
 * This is free software; you can redistribute it and/or modify it
 * under the terms of the GNU Lesser General Public License as
 * published by the Free Software Foundation; either version 2.1 of
 * the License, or (at your option) any later version.
 *
 * This software is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the GNU
 * Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public
 * License along with this software; if not, write to the Free
 * Software Foundation, Inc., 51 Franklin St, Fifth Floor, Boston, MA
 * 02110-1301 USA, or see the FSF site: http://www.fsf.org.
 */
package org.xwiki.contrib.notes;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.xwiki.model.reference.DocumentReference;
import org.xwiki.model.script.ModelScriptService;
import org.xwiki.rendering.RenderingScriptServiceComponentList;
import org.xwiki.rendering.internal.configuration.DefaultRenderingConfigurationComponentList;
import org.xwiki.rendering.macro.Macro;
import org.xwiki.test.annotation.ComponentList;
import org.xwiki.test.page.HTML50ComponentList;
import org.xwiki.test.page.PageTest;
import org.xwiki.test.page.TestNoScriptMacro;
import org.xwiki.test.page.XWikiSyntax21ComponentList;

import com.xpn.xwiki.doc.XWikiDocument;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Page test for {@code Notes.WebHome}.
 *
 * @version $Id$
 */
@ComponentList({
    ModelScriptService.class,
    TestNoScriptMacro.class,
    TestDocumentTreeMacro.class
})
@RenderingScriptServiceComponentList
@DefaultRenderingConfigurationComponentList
@HTML50ComponentList
@XWikiSyntax21ComponentList
class NotesWebHomePageTest extends PageTest
{
    private static final DocumentReference NOTES_HOME = new DocumentReference("xwiki", "Notes", "WebHome");

    @Test
    void documentTreeRootWithSpecialCharacters() throws Exception
    {
        XWikiDocument notesHome = loadPage(NOTES_HOME);
        XWikiDocument currentDocument = new XWikiDocument(
            new DocumentReference("xwiki", "Main", "x\" /}}{{noscript /}}{{documentTree root=\"y"));
        this.context.setDoc(currentDocument);

        notesHome.getRenderedContent(this.context);

        TestDocumentTreeMacro documentTree = this.componentManager.getInstance(Macro.class, "documentTree");
        assertEquals(List.of("document:xwiki:Main.x\" /}}{{noscript /}}{{documentTree root=\"y"),
            documentTree.getRoots());
    }
}
