def call(String url, String branch){
  echo "This is cloninggth code."
  git url: "${url}", branch: "${branch}"
  echo "Code cloning successfully."
}
