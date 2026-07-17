import java.util.Random;

class WordBank {
    private static final String[] WORDS = {
            "apple","banana","orange","grape","mango","peach","pear","plum","melon","kiwi",
            "computer","keyboard","monitor","printer","scanner","internet","website","browser","software","hardware",
            "program","compiler","debugger","variable","function","method","object","class","inheritance","polymorphism",
            "school","college","university","teacher","student","subject","lecture","assignment","project","exam",
            "science","physics","chemistry","biology","mathematics","history","geography","economics","politics","philosophy",
            "country","village","city","capital","nation","island","mountain","river","ocean","desert",
            "football","cricket","hockey","tennis","badminton","volleyball","basketball","baseball","golf","boxing",
            "doctor","engineer","lawyer","farmer","pilot","driver","artist","singer","actor","manager",
            "kitchen","bedroom","bathroom","garden","garage","balcony","window","door","ceiling","floor",
            "animal","tiger","lion","elephant","giraffe","zebra","monkey","rabbit","kangaroo","panda",
            "flower","rose","tulip","sunflower","orchid","jasmine","lavender","lotus","daisy","lily",
            "summer","winter","autumn","spring","morning","evening","midnight","sunrise","sunset","holiday",
            "music","guitar","piano","violin","drums","trumpet","flute","melody","rhythm","movie",
            "energy","battery","electricity","magnet","radiation","temperature","pressure","density","velocity","acceleration",
            "airport","station","highway","traffic","vehicle","bicycle","motorcycle","airplane","helicopter","submarine",
            "friend","family","mother","father","brother","sister","uncle","aunt","cousin","grandfather",
            "coffee","tea","juice","water","sandwich","burger","pizza","pasta","noodles","salad",
            "language","english","arabic","urdu","hindi","french","german","italian","spanish","turkish",
            "library","museum","stadium","market","restaurant","hotel","factory","office","laboratory","camera",
            "diamond","silver","gold","bronze","copper","iron","steel","plastic","rubber","cotton",
            "weather","climate","rainfall","snowfall","humidity","storm","hurricane","cyclone","tornado","earthquake",
            "security","privacy","password","username","encryption","firewall","antivirus","malware","hacker","cybersecurity",
            "machine","robot","automation","artificial","intelligence","algorithm","simulation","prediction","analysis","optimization",
            "bridge","building","tower","apartment","castle","palace","temple","mosque","church","monument",
            "economy","finance","banking","currency","investment","budget","salary","business","marketing","advertisement",
            "thread","process","memory","storage","system","kernel","device","application","interface","architecture",
            "networking","wireless","bluetooth","satellite","modem","router","switch","bandwidth","download","upload",
            "strength","weakness","ability","talent","creativity","motivation","leadership","teamwork","communication","confidence",
            "calendar","schedule","deadline","meeting","appointment","interview","presentation","discussion","strategy","planning",
            "puzzle","mystery","treasure","adventure","survival","strategy","warrior","soldier","knight","samurai",
            "galaxy","nebula","blackhole","supernova","telescope","observatory","meteorite","spacesuit","trajectory","cosmos",
            "developer","designer","architect","administrator","operator","technician","consultant","specialist","analyst","coordinator",
            "rectangle","triangle","pentagon","hexagon","octagon","cylinder","sphere","pyramid","cuboid","polygon"
    };

    public static String getRandomWord() {
        Random random = new Random();
        return WORDS[random.nextInt(WORDS.length)];
    }
}