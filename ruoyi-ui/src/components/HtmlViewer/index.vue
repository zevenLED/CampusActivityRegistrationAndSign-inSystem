<template>
  <div
    class="html-viewer"
    v-html="processedContent"
    :class="{ 'read-only': readOnly }"
  ></div>
</template>

<script>
export default {
  name: 'HtmlViewer',
  props: {
    // HTML内容
    content: {
      type: String,
      default: ''
    },
    // 是否只读模式
    readOnly: {
      type: Boolean,
      default: true
    }
  },
  computed: {
    processedContent() {
      if (!this.content) return ''

      // 处理换行显示
      let processed = this.content
        .replace(/<br\s*\/?>/gi, '<br/>') // 统一br标签
        .replace(/\n/g, '<br/>') // 文本换行转HTML换行

      return processed
    }
  }
}
</script>

<style scoped>
.html-viewer {
  line-height: 1.6;
  word-wrap: break-word;
  white-space: pre-wrap; /* 保持空格和换行 */
}

/* 确保换行正确显示 */
.html-viewer br {
  display: block;
  content: "";
  margin: 4px 0;
}

.html-viewer p {
  margin: 0 0 8px 0;
  line-height: 1.6;
}

.html-viewer p:last-child {
  margin-bottom: 0;
}

/* 处理其他HTML标签 */
.html-viewer h1, .html-viewer h2, .html-viewer h3,
.html-viewer h4, .html-viewer h5, .html-viewer h6 {
  margin: 16px 0 8px 0;
  font-weight: bold;
}

.html-viewer h1 { font-size: 1.8em; }
.html-viewer h2 { font-size: 1.6em; }
.html-viewer h3 { font-size: 1.4em; }
.html-viewer h4 { font-size: 1.2em; }
.html-viewer h5 { font-size: 1.1em; }
.html-viewer h6 { font-size: 1em; }

.html-viewer ul, .html-viewer ol {
  margin: 8px 0;
  padding-left: 20px;
}

.html-viewer li {
  margin: 4px 0;
}

.html-viewer blockquote {
  border-left: 4px solid #ddd;
  margin: 8px 0;
  padding: 8px 16px;
  background: #f9f9f9;
}

.html-viewer code {
  background: #f5f5f5;
  padding: 2px 4px;
  border-radius: 3px;
  font-family: 'Courier New', monospace;
}

.html-viewer img {
  max-width: 100%;
  height: auto;
  margin: 8px 0;
}

.html-viewer strong {
  font-weight: bold;
}

.html-viewer em {
  font-style: italic;
}

.html-viewer u {
  text-decoration: underline;
}

.html-viewer s {
  text-decoration: line-through;
}

/* 只读模式样式 */
.html-viewer.read-only {
  user-select: text;
  cursor: text;
}
</style>