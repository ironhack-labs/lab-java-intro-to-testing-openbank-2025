    package org.example;

    public class JavaKeywordChecker {
        public static boolean containsJavaKeyword(String sentence){

            String[] words=sentence.split("\\W+");

            final String[] KEYWORDS={"abstract","assert","boolean","break","byte","case","catch","char","class",
                    "const","continue","default","do","double","else","enum","extends","final",
                    "finally","float","for","goto","if","implements","import","instanceof",
                    "int","interface","long","native","new","package","private","protected",
                    "public","return","short","static","strictfp","super","switch","synchronized",
                    "this","throw","throws","transient","try","void","volatile","while"};

            for(String word:words){
                for(String keyword:KEYWORDS){
                    if(word.equals(keyword)){
                        return true;
                    }
                }
            }
            return false;
        }
    }
