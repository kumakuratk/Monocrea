# FE
ソート順を数字順にしてください。

# BE
SonarQube for IDEによる警告を修正してください。  
(`code --install-extension sonarsource.sonarlint-vscode` でインストールされた拡張機能)

# E2E
`pnpm run test:mock` は `json-server + dev:mock` を想定していますが1件 Failure となりました。  
再現性があるかご確認お願いします。  
E2E 結果: `mono-e2e/playwright-report.zip`

---

修正は main ブランチの直接更新で問題ありません。