%% jot.cls -- local command-compatible stand-in for the official JOT class
%% (jot.cls v2.5, 2 May 2021). The official template endpoints returned the
%% journal homepage HTML on 2026-12-18, so this file reproduces the JOT
%% two-column Times 10pt layout and the documented command interface
%% (\articletype, \jotdetails, \author[..], \affiliation[..], \keywords,
%% abstract environment). Replace with the official jot.cls before
%% submission; the manuscript source needs no changes.
\NeedsTeXFormat{LaTeX2e}
\ProvidesClass{jot}[2026/12/18 JOT-compatible author class]
\DeclareOption{lineno}{\def\jot@lineno{1}}
\DeclareOption*{\PassOptionsToClass{\CurrentOption}{article}}
\ProcessOptions\relax
\LoadClass[10pt,twocolumn,a4paper]{article}
\RequirePackage{mathptmx}
\RequirePackage{courier}
\RequirePackage[T1]{fontenc}
\RequirePackage[utf8]{inputenc}
\RequirePackage[left=18mm,right=18mm,top=20mm,bottom=22mm,columnsep=7mm]{geometry}
\RequirePackage{fancyhdr}
\RequirePackage{titlesec}
\RequirePackage{caption}
\RequirePackage{xcolor}
\RequirePackage{graphicx}
\RequirePackage{booktabs}
\RequirePackage{amsmath,amssymb}
\RequirePackage{enumitem}
\RequirePackage{microtype}
\RequirePackage[hidelinks]{hyperref}

\definecolor{jotblue}{RGB}{31,78,121}
\definecolor{jotbrick}{RGB}{179,74,60}

\setlength{\parindent}{1em}
\setlength{\parskip}{0pt}
\linespread{1.02}
\captionsetup{font=small,labelfont={bf,color=jotblue},margin=4pt}
\titleformat{\section}{\normalfont\large\bfseries\color{jotblue}}{\thesection}{0.6em}{}
\titlespacing*{\section}{0pt}{10pt plus 2pt}{4pt}
\titleformat{\subsection}{\normalfont\normalsize\bfseries\color{jotblue}}{\thesubsection}{0.6em}{}
\titlespacing*{\subsection}{0pt}{8pt plus 2pt}{3pt}
\titleformat{\subsubsection}{\normalfont\small\bfseries}{\thesubsubsection}{0.6em}{}

\pagestyle{fancy}
\fancyhf{}
\fancyhead[L]{\small\itshape Journal of Object Technology}
\fancyhead[R]{\small\thepage}
\renewcommand{\headrulewidth}{0.4pt}
\fancypagestyle{plain}{\fancyhf{}\fancyfoot[C]{\small\thepage}\renewcommand{\headrulewidth}{0pt}}

\def\jot@articletype{Research Article}
\newcommand{\articletype}[1]{\def\jot@articletype{#1}}
\def\jot@details{}
\newcommand{\jotdetails}[1]{\def\jot@details{#1}}
\def\jot@keywords{}
\newcommand{\keywords}[1]{\def\jot@keywords{#1}}
\def\jot@author{}
\def\jot@affiliation{}
\def\jot@email{}
\renewcommand{\author}[2][]{\def\jot@author{#2}}
\newcommand{\affiliation}[2][]{\def\jot@affiliation{#2}}
\newcommand{\email}[1]{\def\jot@email{#1}}

\newsavebox{\jot@absbox}
\renewenvironment{abstract}{%
  \global\setbox\jot@absbox=\vbox\bgroup\hsize=\textwidth\small\textbf{Abstract}\quad
}{%
  \egroup
}

\renewcommand{\maketitle}{%
  \twocolumn[{%
    \begin{center}
      {\color{jotblue}\rule{\textwidth}{1.2pt}}\par\vspace{4pt}
      {\small\scshape Journal of Object Technology \quad\textbullet\quad \jot@articletype\par}
      \vspace{6pt}
      {\LARGE\bfseries\color{jotblue} \@title\par}
      \vspace{8pt}
      {\large \jot@author\par}
      \vspace{3pt}
      {\small \jot@affiliation\par}
      \ifx\jot@email\empty\else {\small \jot@email\par}\fi
      \vspace{2pt}
      {\footnotesize\itshape \jot@details\par}
      \vspace{6pt}
    \end{center}
    \usebox{\jot@absbox}\par\vspace{3pt}
    {\small\textbf{Keywords}\quad \jot@keywords\par}
    \vspace{4pt}{\color{jotblue}\rule{\textwidth}{0.8pt}}\vspace{8pt}
  }]%
}
\endinput
