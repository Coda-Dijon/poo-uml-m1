import { defineMermaidSetup } from '@slidev/types'

// Mermaid mesure le texte avec la police qu'on lui donne : on lui donne celle du thème,
// sinon les libellés des classes sont tronqués
export default defineMermaidSetup(() => ({
  theme: 'neutral',
  // Libellés en texte SVG natif : pas de boîte HTML de largeur fixe qui coupe le texte
  htmlLabels: false,
  // Retour à la ligne des flowcharts : on coupe sur les <br/>, pas au milieu des mots
  flowchart: { wrappingWidth: 400 },
  fontFamily: "'Lexend Variable', sans-serif",
  themeVariables: {
    fontFamily: "'Lexend Variable', sans-serif",
  },
}))
