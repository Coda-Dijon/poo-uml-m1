import { defineShikiSetup } from '@slidev/types'

// Thème de code aux couleurs Coda : fond bleu nuit, mots-clés en jaune-vert.
const coda = {
  name: 'coda-night',
  type: 'dark' as const,
  colors: { 'editor.background': '#080331', 'editor.foreground': '#E8E6F5' },
  tokenColors: [
    { scope: ['comment', 'punctuation.definition.comment'], settings: { foreground: '#8C88B8', fontStyle: 'italic' } },
    { scope: ['keyword', 'storage', 'storage.type', 'storage.modifier', 'keyword.control', 'keyword.operator.new', 'constant.language'], settings: { foreground: '#DDF849', fontStyle: 'bold' } },
    { scope: ['entity.name.type', 'entity.name.class', 'support.class', 'entity.other.inherited-class', 'storage.type.java', 'storage.type.generic.java', 'storage.type.object.array.java'], settings: { foreground: '#7FD6FF' } },
    { scope: ['entity.name.function', 'meta.method-call', 'support.function'], settings: { foreground: '#FFB86B' } },
    { scope: ['string', 'string.quoted'], settings: { foreground: '#9BF0B4' } },
    { scope: ['constant.numeric', 'constant.other', 'variable.other.enummember', 'constant.other.enum'], settings: { foreground: '#FF8FC7' } },
    { scope: ['storage.type.annotation', 'punctuation.definition.annotation', 'meta.declaration.annotation'], settings: { foreground: '#C9A6FF' } },
    { scope: ['variable.parameter'], settings: { foreground: '#FFFFFF', fontStyle: 'italic' } },
    { scope: ['punctuation', 'meta.brace', 'keyword.operator'], settings: { foreground: '#B9B5DA' } },
  ],
}

export default defineShikiSetup(() => ({
  themes: { light: coda, dark: coda },
}))
